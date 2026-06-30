package com.lolaspeak.lolaspeak.modules.wordslist.interactor

import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WordsListInteractor(
    private val presenter: WordsListPresenterInput,
    private val networking: WordsListNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val activitySource: Source,
    private val wordsCollectionKind: WordsCollectionKind,
    private val packId: Int,
    packTitle: String,
    private val packIcon: String,
    packEmoji: String,
    private val difficulty: String,
    private val wordsCount: Int,
) : WordsListInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private val translationsEnabled: Boolean =
        localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE

    private var feedbackRequested: Boolean = false
    private var feedbackWords: List<java.lang.Integer>? = null
    private var feedbackPackId: java.lang.Integer? = null
    private var fetchItemsJob: Job? = null
    private var wordsItems: List<WordListItem> = emptyList()
    private var practiceAvailable: Boolean = false
    private var secondsNextPractice: Long = 0L
    private var canShowWidgetPicker: Boolean = false
    private var packTitle: String = packTitle
    private var packEmoji: String = packEmoji

    private val hasWordsAvailableForPractice: Boolean
        get() = wordsItems.any { it.isAvailableForPractice }

    override fun initialize() {
        fetchItems()
        checkXpChange()
        if (feedbackRequested) {
            feedbackRequested = false
            val wordsPracticeCount = localStorage.getWordsPracticeCount(user.id)
            val showWidgetModal = (wordsPracticeCount - 1) % 15 == 0 &&
                !localStorage.getDailyWordsWidgetModalShown(user.id, wordsPracticeCount)
            if (canShowWidgetPicker && showWidgetModal) {
                localStorage.setDailyWordsWidgetModalShown(user.id, wordsPracticeCount, true)
                presenter.presentDailyWordsWidgetModal()
            } else {
                showFeedback()
            }
        }
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    override fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean) {
        this.canShowWidgetPicker = canShowWidgetPicker
    }

    override fun showFeedback() {
        if (localStorage.getFirstWordsFeedbackShown(user.id)) {
            presenter.presentFiveStarRateModal()
        } else {
            localStorage.setFirstWordsFeedbackShown(user.id, true)
            presenter.presentFirstWordsFeedbackModal(packId)
        }
    }

    override fun trackDailyWordsWidgetModalResult(result: Boolean) {
        if (result) {
            mixpanelAnalytics.WIDGET_ADD(Source.WORDS)
        } else {
            mixpanelAnalytics.WIDGET_SKIP(Source.WORDS)
        }
    }

    override fun requestDeleteItem(position: Int) {
        launch(Dispatchers.IO) {
            val itemToDelete = wordsItems.getOrNull(position) ?: return@launch
            val idToDelete = itemToDelete.id
            val result = when (wordsCollectionKind) {
                WordsCollectionKind.FAVORITES ->
                    networking.deleteWordFromFavorites(idToDelete) as? OkResponse
                WordsCollectionKind.USER_PACKS ->
                    networking.deleteWordFromCollection(packId, idToDelete) as? OkResponse
                else -> return@launch
            }
            if (result?.ok != true) return@launch
            withContext(Dispatchers.Main) {
                val mutableList = wordsItems.toMutableList()
                mutableList.removeAt(position)
                wordsItems = mutableList.map { it.copy() }
                wordsItems.firstOrNull()?.showTopLine = true
                presentWordItems()
            }
        }
    }

    override fun wordItemClicked(item: WordListItem) {
        if (item.isAvailableForPractice) return
        presenter.presentWordInReviewHint()
    }

    override fun requestWordsUserPackMenuModal() {
        presenter.presentWordsUserPackMenuModal()
    }

    override fun requestDeleteCollectionAlert() {
        presenter.presentDeleteCollectionAlert(packTitle)
    }

    override fun requestDeleteCollection() {
        launch(Dispatchers.IO) {
            val response = networking.deleteCollection(packId) as? OkResponse
            if (response?.ok == true) {
                close()
            }
        }
    }

    override fun requestRenameCollection() {
        if (packId == 0 || packTitle.isEmpty() || packEmoji.isEmpty()) return
        presenter.presentRenameCollection(packId, packTitle, packEmoji)
    }

    override fun requestCollectionDataUpdate(newTitle: String, newEmoji: String) {
        packTitle = newTitle
        packEmoji = newEmoji
        presentWordItems()
    }

    override fun wordsTimerFinished() {
        practiceAvailable = true
        secondsNextPractice = 0L
        presentWordItems(practiceAvailableOverride = true, secondsOverride = 0L)
    }

    private fun fetchItems() {
        fetchItemsJob?.cancel()
        fetchItemsJob = launch(Dispatchers.IO) {
            val sortKind = localStorage.currentWordsSortKind
            val items = when (wordsCollectionKind) {
                WordsCollectionKind.COMPLETED -> {
                    val response = networking.getCompletedWords(sortKind) as? WordsCompletedPackResponse
                        ?: return@launch
                    practiceAvailable = response.practiceAvailable
                    secondsNextPractice = response.secondsNextPractice
                    response.completed.map { it.toWordListItem(isAvailableForPractice = true) }
                }
                WordsCollectionKind.IN_PROGRESS -> {
                    val response = networking.getInProgressWords(sortKind) as? WordsInProgressPackResponse
                        ?: return@launch
                    practiceAvailable = response.practiceAvailable
                    secondsNextPractice = response.secondsNextPractice
                    response.inProgress.map { it.toWordListItem(isAvailableForPractice = true) }
                }
                WordsCollectionKind.PACKS -> {
                    val response = networking.getBuiltInWordsPack(packId, sortKind) as? WordsBuiltInPackResponse
                        ?: return@launch
                    practiceAvailable = response.practiceAvailable
                    secondsNextPractice = response.secondsNextPractice
                    response.data.map { it.toWordListItem() }
                }
                WordsCollectionKind.FAVORITES -> {
                    val response = networking.getFavoriteWordsPack(sortKind) as? WordsUserPackResponse
                        ?: return@launch
                    practiceAvailable = response.practiceAvailable
                    secondsNextPractice = response.secondsNextPractice
                    response.data.map { it.toWordListItem() }
                }
                WordsCollectionKind.USER_PACKS -> {
                    val response = networking.getUserWordsPack(packId, sortKind) as? WordsUserPackResponse
                        ?: return@launch
                    practiceAvailable = response.practiceAvailable
                    secondsNextPractice = response.secondsNextPractice
                    response.data.map { it.toWordListItem() }
                }
                else -> return@launch
            }
            wordsItems = items
            if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
                wordsItems.firstOrNull()?.showTopLine = true
            }
            withContext(Dispatchers.Main) {
                presenter.presentStop()
                presentWordItems()
                presenter.presentLoaderState(false)
                if (wordsCollectionKind == WordsCollectionKind.IN_PROGRESS && wordsItems.isNotEmpty()) {
                    if (!localStorage.getWordsListReviewButtonTooltipShown(user.id)) {
                        localStorage.setWordsListReviewButtonTooltipShown(user.id, true)
                        presenter.presentWordsListReviewButtonTooltip()
                    }
                }
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestPlay(position: Int) {
        var previousPlayingIndex = -1
        wordsItems = wordsItems.map { it.copy() }
        wordsItems.forEachIndexed { index, item ->
            if (item.isPlaying) {
                previousPlayingIndex = index
                item.isPlaying = false
            }
        }
        val itemToPlay = wordsItems.getOrNull(position)
        if (itemToPlay != null && itemToPlay.voiceOver.isNotEmpty()) {
            itemToPlay.isPlaying = true
            presenter.presentPlay(itemToPlay.voiceOver)
        }
        if (previousPlayingIndex != -1 || itemToPlay != null) {
            presenter.presentItemUpdate(wordsItems)
        }
    }

    override fun requestStop() {
        requestAudioFinished()
        presenter.presentStop()
    }

    override fun requestAudioFinished() {
        wordsItems = wordsItems.map { it.copy() }
        val playingIndex = wordsItems.indexOfFirst { it.isPlaying }
        if (playingIndex != -1) {
            wordsItems[playingIndex].isPlaying = false
            presenter.presentItemUpdate(wordsItems)
        }
    }

    override fun requestSortModal() {
        val currentWordsSortKind = localStorage.currentWordsSortKind
        presenter.presentSortModal(
            listOf(
                SortKindItem(currentWordsSortKind == SortKind.WORD_AZ, SortKind.WORD_AZ),
                SortKindItem(currentWordsSortKind == SortKind.WORD_ZA, SortKind.WORD_ZA),
                SortKindItem(currentWordsSortKind == SortKind.CREATED_DESC, SortKind.CREATED_DESC),
                SortKindItem(currentWordsSortKind == SortKind.CREATED_ASC, SortKind.CREATED_ASC),
            ),
        )
    }

    override fun requestSort(sortKind: SortKind) {
        localStorage.currentWordsSortKind = sortKind
        fetchItems()
    }

    override fun requestWordsPractice() {
        if (practiceAvailable) {
            var wordIds: List<Int> = emptyList()
            if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
                wordIds = wordsItems.filter { it.isAvailableForPractice }.map { it.id }
                if (wordIds.isEmpty()) return
            }
            presenter.presentWordsPractice(
                wordsCollectionKind,
                wordIds.map { java.lang.Integer(it) },
                packId,
                difficulty,
                wordsCount,
            )
        } else {
            showPaywall()
        }
    }

    private fun showPaywall() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType ?: return
        if (paywallType == PaywallType.NONE) return
        if (paywallType == PaywallType.WINBACK_OFFER) {
            presenter.presentWinbackOffer()
        } else {
            presenter.presentPaywall()
        }
    }

    override fun requestFeedback(packId: java.lang.Integer, words: List<java.lang.Integer>) {
        feedbackRequested = true
        feedbackPackId = packId
        feedbackWords = words
    }

    override fun sendFiveStarRateResult(result: Int) {
        launch(Dispatchers.IO) {
            val data = UnspeakableItemFeedbackRequestData(
                appName = "Lola Speak",
                appVersion = BuildConfig.VERSION_NAME,
                pack = feedbackPackId ?: java.lang.Integer(packId),
                platform = "android",
                rate = java.lang.Integer(result),
                words = feedbackWords.orEmpty(),
            )
            networking.sendUnspeakableItemFeedback(data)
        }
    }

    private fun presentWordItems(
        practiceAvailableOverride: Boolean? = null,
        secondsOverride: Long? = null,
    ) {
        presenter.presentWordItems(
            wordsCollectionKind,
            packTitle,
            packIcon,
            packEmoji,
            wordsItems,
            practiceAvailableOverride ?: practiceAvailable,
            secondsOverride ?: secondsNextPractice,
            hasWordsAvailableForPractice,
        )
    }

    private fun WordsProgressPackItem.toWordListItem(isAvailableForPractice: Boolean = true): WordListItem {
        return WordListItem(
            id = id,
            text = word,
            trainTotal = trainTotal,
            mistakeTotal = mistakeTotal,
            completed = completed,
            translation = translation,
            description = description.joinToString("\n"),
            voiceOver = voiceOver,
            isAvailableForPractice = isAvailableForPractice,
            translationsEnabled = translationsEnabled,
            wordsCollectionKind = wordsCollectionKind,
        )
    }

    private fun WordsBuiltInPackItem.toWordListItem(): WordListItem {
        return WordListItem(
            id = word.id,
            text = word.text,
            trainTotal = trainTotal,
            mistakeTotal = mistakeTotal,
            completed = completed,
            translation = word.translation,
            description = word.description.joinToString("\n"),
            voiceOver = word.voiceOver,
            isAvailableForPractice = true,
            translationsEnabled = translationsEnabled,
            wordsCollectionKind = wordsCollectionKind,
        )
    }

    private fun WordsUserPackItem.toWordListItem(): WordListItem {
        return WordListItem(
            id = word.id,
            text = word.text,
            trainTotal = trainTotal,
            mistakeTotal = mistakeTotal,
            completed = completed,
            translation = word.translation,
            description = word.description.joinToString("\n"),
            voiceOver = word.voiceOver,
            isAvailableForPractice = isAvailableForPractice,
            translationsEnabled = translationsEnabled,
            wordsCollectionKind = wordsCollectionKind,
        )
    }
}
