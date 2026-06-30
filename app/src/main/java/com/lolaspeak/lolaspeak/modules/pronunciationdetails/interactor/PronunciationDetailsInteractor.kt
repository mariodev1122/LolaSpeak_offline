package com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor

import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PronunciationDetailsInteractor(
    private val presenter: PronunciationDetailsPresenterInput,
    private val networking: FavoritesAddNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val phraseText: String,
    private val phraseId: Int,
    private val phraseTranscription: String,
    private val pronunciationResults: List<Float>,
    private val sensitivity: Int,
    private val transcriptionElements: List<TranscriptionElement>,
) : PronunciationDetailsInteractorInput, CoroutineScope by MainScope() {

    private var currentWordIndex: Int = -1
    private var currentSymbolIndex: Int = -1
    private val pronunciationDetailsData: MutableList<PronunciationDetailsItem> = mutableListOf()

    private val currentWord: PronunciationDetailsItem?
        get() = pronunciationDetailsData.getOrNull(currentWordIndex)

    private val currentSymbol: TranscriptionElementItem?
        get() = currentWord?.transcriptionElements?.getOrNull(currentSymbolIndex)

    override fun initialize() {
        mixpanelAnalytics.PRONUNCIATION_DETAILS_VIEW(phraseText)
        val words = phraseText.trim()
            .replace(Regex("[.,:;?!]"), "")
            .split(" ")
        val transcriptions = phraseTranscription.trim().split(" ")
        if (words.size != transcriptions.size) {
            close()
            return
        }

        words.zip(transcriptions).forEach { (word, transcriptionRaw) ->
            val transcription = transcriptionRaw.replace(".", "")
            val elements = mutableListOf<TranscriptionElementItem>()
            var remaining = transcription
            while (remaining.isNotEmpty()) {
                val element = transcriptionElements.firstOrNull {
                    remaining.startsWith(it.symb, ignoreCase = true)
                }
                if (element != null) {
                    elements.add(TranscriptionElementItem.createFromModel(element))
                    remaining = remaining.substring(element.symb.length)
                } else {
                    break
                }
            }
            pronunciationDetailsData.add(
                PronunciationDetailsItem(
                    word = word,
                    transcription = transcriptionRaw,
                    transcriptionElements = elements,
                ),
            )
        }

        if (pronunciationDetailsData.isEmpty()) {
            close()
            return
        }

        var wordSearchFrom = 0
        for (item in pronunciationDetailsData) {
            val start = phraseText.indexOf(item.word, wordSearchFrom, ignoreCase = false)
            if (start != -1) {
                item.wordStartIndex = start
                item.wordEndIndex = start + item.word.length
                wordSearchFrom = item.wordEndIndex
            }
        }

        var transcriptionSearchFrom = 0
        for (item in pronunciationDetailsData) {
            val start = phraseTranscription.indexOf(item.transcription, transcriptionSearchFrom, ignoreCase = false)
            if (start != -1) {
                item.transcriptionStartIndex = start
                item.transcriptionEndIndex = start + item.transcription.length
                transcriptionSearchFrom = item.transcriptionEndIndex
                var symbolSearchFrom = 0
                for (symbol in item.transcriptionElements) {
                    val symbolStart = item.transcription.indexOf(symbol.symb, symbolSearchFrom, ignoreCase = false)
                    if (symbolStart != -1) {
                        symbol.startIndex = item.transcriptionStartIndex + symbolStart
                        symbol.endIndex = item.transcriptionStartIndex + symbolStart + symbol.symb.length
                        symbolSearchFrom = symbolStart + symbol.symb.length
                    }
                }
            }
        }

        val processed = PronunciationServiceType.processRecognitionResult(
            phraseTranscription.cleaned,
            sensitivity,
            pronunciationResults,
        )
        for (item in pronunciationDetailsData) {
            for (symbol in item.transcriptionElements) {
                when {
                    symbol.isIn(processed.incorrectIndices) ->
                        symbol.recognitionState = TranscriptionElementItem.RecognitionState.INCORRECT
                    symbol.isIn(processed.errorIndices) ->
                        symbol.recognitionState = TranscriptionElementItem.RecognitionState.ERROR
                    symbol.isIn(processed.correctIndices) ->
                        symbol.recognitionState = TranscriptionElementItem.RecognitionState.CORRECT
                }
            }
        }

        launch(Dispatchers.IO) {
            val sentenceToWordsResponse =
                networking.sentenceToWords(phraseText, phraseId, "") as? SentenceToWordsResponse
            if (sentenceToWordsResponse != null) {
                for (item in pronunciationDetailsData) {
                    val wordData = sentenceToWordsResponse.data.find { it.word == item.word }
                    if (wordData != null) {
                        item.wordId = wordData.id
                        item.availableInFavorites = wordData.favorites
                    }
                }
            }
            withContext(Dispatchers.Main) {
                presenter.presentPhraseText(phraseText)
                presenter.presentWords(pronunciationDetailsData)
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun setCurrentWordIndex(index: Int) {
        val previousWord = currentWord?.word
        currentWordIndex = index
        currentWord?.let { word ->
            presenter.presentPhraseTextSelectedWord(word.wordStartIndex, word.wordEndIndex)
            presenter.presentSymbols(word.transcriptionElements)
        }
        presenter.presentScrollProgress(currentWordIndex + 1)
        val currentWordText = currentWord?.word
        if (!previousWord.isNullOrEmpty() && !currentWordText.isNullOrEmpty()) {
            mixpanelAnalytics.PRONUNCIATION_DETAILS_SCROLL_WORD(phraseText, previousWord, currentWordText)
        }
    }

    override fun setCurrentWordByTextClick(index: Int) {
        if (index != -1) {
            presenter.presentWordByIndex(index)
        }
    }

    override fun requestNextWord() {
        if (currentWordIndex == pronunciationDetailsData.size - 1) {
            close()
        } else {
            presenter.presentNextWord()
        }
    }

    override fun playCurrentWordSound() {
        currentWord?.let { word ->
            presenter.presentTextToSpeech(word.word)
            mixpanelAnalytics.PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD(phraseText, word.word)
        }
    }

    override fun stopCurrentWordSound() {
        presenter.presentTextToSpeechStop()
    }

    override fun setCurrentSymbolIndex(position: Int) {
        val previousSymbol = if (currentSymbolIndex != position) currentSymbol?.symb else ""
        currentSymbolIndex = position
        val symbol = currentSymbol ?: return
        if (symbol.watchVideoId != 0 &&
            (symbol.watchImageCover.isNotEmpty() || symbol.watchVideoCover.isNotEmpty())
        ) {
            presenter.presentSymbolWatchButton(symbol.watchImageCover, symbol.watchVideoCover)
        } else {
            presenter.hideSymbolWatchButton()
        }
        val currentWordText = currentWord?.word.orEmpty()
        if (!previousSymbol.isNullOrEmpty() && symbol.symb.isNotEmpty()) {
            mixpanelAnalytics.PRONUNCIATION_DETAILS_SCROLL_SYMBOL(
                phraseText,
                currentWordText,
                previousSymbol,
                symbol.symb,
            )
        }
    }

    override fun playSymbolAudio() {
        val symbol = currentSymbol ?: return
        if (symbol.audio.isEmpty()) return
        presenter.presentSymbolSoundButtonStop()
        presenter.presentSymbolAudioPlay(symbol.audio)
        mixpanelAnalytics.PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL(
            phraseText,
            currentWord?.word.orEmpty(),
            symbol.symb,
        )
    }

    override fun stopSymbolAudio() {
        presenter.presentSymbolAudioStop()
        presenter.presentSymbolSoundButtonPlay()
    }

    override fun openSymbolWatchVideo() {
        val symbol = currentSymbol ?: return
        if (symbol.watchVideoId == 0) return
        presenter.presentSymbolWatchVideo(symbol.watchVideoId)
    }

    override fun addToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        launch(Dispatchers.IO) {
            val word = currentWord ?: return@launch
            val wordId = word.wordId ?: return@launch
            val result = when (wordsCollectionKind) {
                WordsCollectionKind.FAVORITES -> networking.addWordToFavorites(wordId) as? OkResponse
                WordsCollectionKind.USER_PACKS -> networking.addWordToCollection(wordsUserPackId, wordId) as? OkResponse
                else -> return@launch
            }
            if (result?.ok == true) {
                withContext(Dispatchers.Main) {
                    presenter.presentWordAddedNotification(word.word)
                }
            }
        }
    }

    override fun requestWordsCollectionSelector() {
        presenter.presentWordsCollectionSelector()
    }

    override fun close() {
        presenter.close()
    }
}
