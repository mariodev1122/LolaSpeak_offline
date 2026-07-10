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
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.AddWordsCollectionKind
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.lang.Integer
import java.util.Locale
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
            val sentenceToWordsResponse = favoritesAddNetworking.sentenceToWords(
                phraseText,
                phraseId,
                englishLevel,
            )
            if (sentenceToWordsResponse == null) {
                withContext(Dispatchers.Main) { close() }
                return@launch
            }
            val favoriteWordItems = sentenceToWordsResponse.data.mapIndexed { index, item ->
                SentenceToWordsItem(item, index)
            }
            val sortKind = localStorage.currentWordsSortKind
            val wordsData = when (wordsCollectionKind) {
                WordsCollectionKind.FAVORITES ->
                    wordsListNetworking.getFavoriteWordsPack(sortKind) as? WordsUserPackResponse
                WordsCollectionKind.USER_PACKS ->
                    wordsListNetworking.getUserWordsPack(wordsUserPackId, sortKind) as? WordsUserPackResponse
                else -> null
            }
            val addedWordsListItems = wordsData?.data?.map { it.word.id } ?: emptyList()
            favoriteWordItems.forEach { item ->
                item.isAdded = addedWordsListItems.contains(item.id)
            }
            val phraseLower = phraseText.lowercase(Locale.ROOT)
            val mutablePhrase = StringBuilder(phraseLower)
            val multiWordPhrases = mutableListOf<SentenceToWordsItem>()
            val singleWords = mutableListOf<SentenceToWordsItem>()
            favoriteWordItems.forEach { item ->
                if (item.word.contains(' ')) {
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
                val wordLower = wordItem.word.lowercase(Locale.ROOT)
                var searchFrom = 0
                while (searchFrom <= mutablePhrase.length - wordLower.length) {
                    val start = mutablePhrase.indexOf(wordLower, searchFrom)
                    if (start == -1) break
                    val end = start + wordLower.length
                    allRanges.add(FoundRange(start, end, wordItem))
                    for (i in start until end) {
                        mutablePhrase.setCharAt(i, ' ')
                    }
                    searchFrom = start + wordLower.length
                }
            }
            if (allRanges.size > 1) {
                allRanges.sortBy { it.start }
            }
            val wordItemsList = mutableListOf<SentenceToWordsItem>()
            selectableWordItems.clear()
            for (range in allRanges) {
                val state = if (range.item.favorites) {
                    SelectableWordItem.State.NORMAL
                } else {
                    SelectableWordItem.State.DISABLED
                }
                selectableWordItems.add(
                    SelectableWordItem(
                        state = state,
                        startIndex = range.start,
                        endIndex = range.end,
                    ),
                )
                if (range.item.favorites) {
                    wordItemsList.add(
                        range.item.copy(positionInData = selectableWordItems.size - 1),
                    )
                }
            }
            wordItems = wordItemsList
            selectableWordItems.firstOrNull { it.state != SelectableWordItem.State.DISABLED }?.state =
                SelectableWordItem.State.SELECTED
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
            sendWordsAddedEvent(itemToAdd.word)
            val result = when (wordsCollectionKind) {
                WordsCollectionKind.FAVORITES ->
                    favoritesAddNetworking.addWordToFavorites(itemToAdd.id)
                WordsCollectionKind.USER_PACKS ->
                    favoritesAddNetworking.addWordToCollection(wordsUserPackId, itemToAdd.id)
                else -> null
            }
            if (result != null) {
                when (wordsCollectionKind) {
                    WordsCollectionKind.FAVORITES -> {
                        internalAnalyticsV2.wordsAddToCollection(itemToAdd.id, null as Integer)
                        mixpanelAnalytics.WORDS_COLLECTIONS_ADD_WORD(AddWordsCollectionKind.FAVORITES)
                    }
                    WordsCollectionKind.USER_PACKS -> {
                        internalAnalyticsV2.wordsAddToCollection(itemToAdd.id, Integer(wordsUserPackId))
                        mixpanelAnalytics.WORDS_COLLECTIONS_ADD_WORD(AddWordsCollectionKind.USER_COLLECTION)
                    }
                    else -> Unit
                }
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
                    favoritesAddNetworking.deleteWordFromFavorites(itemToRemove.id)
                WordsCollectionKind.USER_PACKS ->
                    favoritesAddNetworking.deleteWordFromCollection(wordsUserPackId, itemToRemove.id)
                else -> null
            }
            val success = result?.ok == true
            if (success) {
                mixpanelAnalytics.FAVORITES_DELETE_WORD(itemToRemove.id)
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
}
