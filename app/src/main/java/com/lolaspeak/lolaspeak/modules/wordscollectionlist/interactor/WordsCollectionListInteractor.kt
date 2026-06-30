package com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking.WordsCollectionListNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WordsCollectionsSourceKind
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WordsCollectionListInteractor(
    private val presenter: WordsCollectionListPresenterInput,
    private val networking: WordsCollectionListNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val source: Source,
) : WordsCollectionListInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null
    private val user: UserInput = User()

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val response = networking.getWordsCollectionsData() as? WordsCollectionsDataResponse
            if (response == null) {
                withContext(Dispatchers.Main) {
                    close()
                }
                return@launch
            }
            val wordsCollections = mutableListOf(
                WordsCollectionListItem(
                    id = Random.nextInt(Int.MIN_VALUE, 0),
                    title = "",
                    emoji = "",
                    type = WordsCollectionListItem.Type.NEW_ITEM,
                    position = 0,
                ),
                WordsCollectionListItem(
                    id = Random.nextInt(Int.MIN_VALUE, 0),
                    title = "",
                    emoji = "",
                    type = WordsCollectionListItem.Type.FAVORITES,
                    position = 1,
                ),
            )
            response.userPacks.forEachIndexed { index, pack ->
                wordsCollections.add(WordsCollectionListItem(pack, index + 2))
            }
            withContext(Dispatchers.Main) {
                presenter.presentWordsCollectionsList(wordsCollections)
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun onCreate() {
        val wordsCollectionsSourceKind = if (source == Source.WORDS) {
            WordsCollectionsSourceKind.WORDS_COLLECTIONS_SECTION
        } else {
            WordsCollectionsSourceKind.FAVORITES
        }
        mixpanelAnalytics.WORDS_COLLECTIONS_VIEW_COLLECTION_LIST(wordsCollectionsSourceKind, true)
    }

    override fun onResume() {
        initialize()
    }

    override fun requestWordsCollectionItem(item: WordsCollectionListItem) {
        when (item.type) {
            WordsCollectionListItem.Type.NEW_ITEM -> {
                presenter.presentWordsCollectionAdd()
            }
            WordsCollectionListItem.Type.FAVORITES -> {
                if (source == Source.WORDS) {
                    presenter.presentWordsList(
                        WordsCollectionKind.FAVORITES,
                        0,
                        "",
                        "",
                        "",
                        "",
                        0,
                    )
                } else {
                    presenter.presentActivityResult(WordsCollectionKind.FAVORITES, 0)
                    close()
                }
            }
            WordsCollectionListItem.Type.USER_PACK -> {
                if (source == Source.WORDS) {
                    presenter.presentWordsList(
                        WordsCollectionKind.USER_PACKS,
                        item.id,
                        item.title,
                        "",
                        item.emoji,
                        "",
                        0,
                    )
                } else {
                    presenter.presentActivityResult(WordsCollectionKind.USER_PACKS, item.id)
                    close()
                }
            }
        }
    }
}
