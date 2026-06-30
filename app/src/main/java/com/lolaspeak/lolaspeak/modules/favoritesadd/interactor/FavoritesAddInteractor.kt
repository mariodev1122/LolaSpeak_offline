package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor

import android.os.Handler
import android.os.Looper
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput
import com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import kotlin.text.Regex

class FavoritesAddInteractor(
    private val presenter: FavoritesAddPresenterInput,
    private val favoritesAddNetworking: FavoritesAddNetworkingInput,
    private val wordsListNetworking: WordsListNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private var phraseText: String,
    private val phraseTranslation: String,
    private val phraseId: Int?,
    private val englishLevel: String?,
    private val wordsAddedSource: FavoritesWordsAddedSource,
    private val topicId: Int,
    private val speakerName: String,
    private val packId: Int,
    private val episodeId: Int,
    private val courseName: String,
    private val tipId: Int,
    private val wordsCollectionKind: WordsCollectionKind,
    private val wordsUserPackId: Int,
) : FavoritesAddInteractorInput, CoroutineScope by MainScope() {

    private var wordItems: MutableList<SentenceToWordsItem> = mutableListOf()
    private val selectableWordItems: MutableList<SelectableWordItem> = mutableListOf()
    private var currentWordIndex: Int = 0

    private val currentWordItem: SentenceToWordsItem?
        get() = wordItems.getOrNull(currentWordIndex)

    private data class FoundRange(
        val start: Int,
        val end: Int,
        val item: SentenceToWordsItem,
    )

    override fun initialize() {
        if (phraseText.isEmpty()) {
            close()
            return
        }
        phraseText = Regex("\\s+").replace(phraseText, " ")
        launch(Dispatchers.IO) {
            withContext(Dispatchers.Main) {
                presenter.presentLoaderState(true)
            }
            val sentenceToWordsResponse = favoritesAddNetworking.sentenceToWords(
                phraseText,
                phraseId ?: 0,
                englishLevel.orEmpty(),
            ) as? SentenceToWordsResponse
            if (sentenceToWordsResponse == null) {
                withContext(Dispatchers.Main) { close() }
                return@launch
            }
            val sortKind = localStorage.currentWordsSortKind
            val wordsData = when (wordsCollectionKind) {
                WordsCollectionKind.FAVORITES ->
                    wordsListNetworking.getFavoriteWordsPack(sortKind) as? WordsUserPackResponse
                WordsCollectionKind.USER_PACKS ->
                    wordsListNetworking.getUserWordsPack(wordsUserPackId, sortKind) as? WordsUserPackResponse
                else -> null
            }
            val addedWordsListItems = wordsData?.data?.map { it.word.id }?.toSet() ?: emptySet()
            val phraseLower = phraseText.lowercase()
            val singleWords = mutableListOf<SentenceToWordsItem>()
            val multiWordPhrases = mutableListOf<SentenceToWordsItem>()
            var favoritesIndex = 0
            for (responseItem in sentenceToWordsResponse.data) {
                val item = responseItem.toSentenceToWordsItem(
                    positionInData = favoritesIndex,
                    isAdded = addedWordsListItems.contains(responseItem.id),
                )
                favoritesIndex++
                if (responseItem.word.contains(' ')) {
                    multiWordPhrases.add(item)
                } else {
                    singleWords.add(item)
                }
            }
            multiWordPhrases.sortByDescending { it.word.length }
            singleWords.sortByDescending { it.word.length }
            val wordsToMap = multiWordPhrases + singleWords
            val allRanges = mutableListOf<FoundRange>()
            for (wordItem in wordsToMap) {
                val wordLower = wordItem.word.lowercase()
                var searchFrom = 0
                while (true) {
                    val start = phraseLower.indexOf(wordLower, searchFrom)
                    if (start == -1) break
                    val end = start + wordLower.length
                    val overlaps = allRanges.any { range ->
                        start < range.end && end > range.start
                    }
                    if (!overlaps) {
                        allRanges.add(
                            FoundRange(
                                start,
                                end,
                                wordItem.copy(positionInData = allRanges.size),
                            ),
                        )
                    }
                    searchFrom = start + 1
                }
            }
            allRanges.sortBy { it.start }
            wordItems = allRanges.map { it.item }.toMutableList()
            selectableWordItems.clear()
            for (range in allRanges) {
                selectableWordItems.add(
                    SelectableWordItem(
                        state = SelectableWordItem.State.NORMAL,
                        startIndex = range.start,
                        endIndex = range.end,
                    ),
                )
            }
            withContext(Dispatchers.Main) {
                presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true)
                presenter.presentWords(
                    wordItems,
                    localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE,
                )
                presenter.presentPhraseText(phraseText, selectableWordItems)
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestPlay() {
        presenter.presentPlayButtons()
        val currentWord = currentWordItem ?: return
        mixpanelAnalytics.FAVORITES_VOICEOVER_TAPPED(currentWord.id)
        presenter.presentPlay(currentWord.word)
        presenter.presentWordStopButton(currentWordIndex)
    }

    override fun requestStop() {
        requestSpeechFinished()
        presenter.presentStop()
    }

    override fun requestSpeechFinished() {
        Handler(Looper.getMainLooper()).post {
            presenter.presentPlayButtons()
        }
    }

    override fun requestAdd() {
        launch(Dispatchers.IO) {
            val itemToAdd = currentWordItem ?: return@launch
            val result = when (wordsCollectionKind) {
                WordsCollectionKind.FAVORITES ->
                    favoritesAddNetworking.addWordToFavorites(itemToAdd.id) as? OkResponse
                WordsCollectionKind.USER_PACKS ->
                    favoritesAddNetworking.addWordToCollection(wordsUserPackId, itemToAdd.id) as? OkResponse
                else -> null
            }
            if (result?.ok == true) {
                sendWordsAddedEvent(itemToAdd.word)
                withContext(Dispatchers.Main) {
                    wordItems.forEachIndexed { index, item ->
                        if (item.id == itemToAdd.id) {
                            item.isAdded = true
                            presenter.presentWordCard(index, true)
                        }
                    }
                }
            }
            withContext(Dispatchers.Main) {
                presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true)
            }
        }
    }

    override fun requestRemove() {
        launch(Dispatchers.IO) {
            val itemToRemove = currentWordItem ?: return@launch
            val result = when (wordsCollectionKind) {
                WordsCollectionKind.FAVORITES ->
                    favoritesAddNetworking.deleteWordFromFavorites(itemToRemove.id) as? OkResponse
                WordsCollectionKind.USER_PACKS ->
                    favoritesAddNetworking.deleteWordFromCollection(wordsUserPackId, itemToRemove.id) as? OkResponse
                else -> null
            }
            val success = result?.ok == true
            if (success) {
                withContext(Dispatchers.Main) {
                    wordItems.forEachIndexed { index, item ->
                        if (item.id == itemToRemove.id) {
                            item.isAdded = false
                            presenter.presentWordCard(index, false)
                        }
                    }
                }
            }
            withContext(Dispatchers.Main) {
                presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true)
            }
        }
    }

    override fun setCurrentWordIndex(index: Int) {
        currentWordIndex = index
        requestStop()
        presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true)
        for (selectableWordItem in selectableWordItems) {
            if (selectableWordItem.state == SelectableWordItem.State.SELECTED) {
                selectableWordItem.state = SelectableWordItem.State.NORMAL
            }
        }
        val positionInData = currentWordItem?.positionInData ?: -1
        if (positionInData != -1) {
            selectableWordItems.getOrNull(positionInData)?.state = SelectableWordItem.State.SELECTED
            presenter.presentPhraseText(phraseText, selectableWordItems)
        }
    }

    override fun setCurrentWordByTextClick(index: Int) {
        val wordIndex = wordItems.indexOfFirst { it.positionInData == index }
        if (wordIndex != -1) {
            presenter.presentWordByIndex(wordIndex)
        }
    }

    private fun sendWordsAddedEvent(word: String) {
        try {
            val json = JSONObject()
            json.put("source", wordsAddedSource)
            json.put("word", word)
            if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE_PRONUNCIATION ||
                wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_EPISODE ||
                wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE ||
                wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE_TIP
            ) {
                json.put("episodeID", episodeId)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_TIP ||
                wordsAddedSource == FavoritesWordsAddedSource.INBOX_TIP ||
                wordsAddedSource == FavoritesWordsAddedSource.WATCH_TIP ||
                wordsAddedSource == FavoritesWordsAddedSource.PRONUNCIATION_DETAILS_TIP
            ) {
                json.put("tipID", tipId)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_VIDEO) {
                json.put("videoID", tipId)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE) {
                json.put("courseName", courseName)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_PRONUNCIATION) {
                json.put("packID", packId)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.CHAT) {
                json.put("topicID", topicId)
                json.put("speakerName", speakerName)
            }
            mixpanelAnalytics.FAVORITES_WORDS_ADDED(json)
        } catch (_: Exception) {
        }
    }

    private fun SentenceToWordsResponseItem.toSentenceToWordsItem(
        positionInData: Int,
        isAdded: Boolean,
    ): SentenceToWordsItem {
        return SentenceToWordsItem(
            description = description?.joinToString("\n").orEmpty(),
            favorites = favorites,
            isAdded = isAdded,
            id = id,
            lemmaBase = lemma?.base.orEmpty(),
            lemmaType = lemma?.type.orEmpty(),
            positionInData = positionInData,
            transcription = transcription.orEmpty(),
            translation = translation.orEmpty(),
            voiceOver = voiceOver.orEmpty(),
            word = word,
        )
    }
}
