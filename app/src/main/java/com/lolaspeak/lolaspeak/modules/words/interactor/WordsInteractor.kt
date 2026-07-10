package com.lolaspeak.lolaspeak.modules.words.interactor

import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput
import com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultData as NetworkLeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsAchievement
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCategory as NetworkWordsCategory
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsOffset
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource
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
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WordsInteractor(
    private val presenter: WordsPresenterInput,
    private val localStorage: LocalStorageInput,
    private val wordsNetworking: WordsNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
) : WordsInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null
    private var isInitialized: Boolean = false
    private val user: UserInput = User()
    private var feedbackRequested: Boolean = false
    private var feedbackWords: List<Int>? = null
    private var wordsOffsets: List<WordsOffset> = emptyList()
    private var unspeakableWordsCount: Int = 2
    private var practiceAvailable: Boolean = false
    private var secondsNextPractice: Long = 0L
    private var totalCompleted: Int = 0
    private var totalTodayCompleted: Int = 0
    private var totalInProgress: Int = 0
    private var totalTodayInProgress: Int = 0
    private var isVocabularyTestCompleted: Boolean = false
    private var canShowWidgetPicker: Boolean = false

    override fun onResume() {
        mixpanelAnalytics.WORDS_VIEW()
        updateData()
        checkXpChange()
        checkNewAchievements()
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
            presenter.presentFirstWordsFeedbackModal()
        }
    }

    private fun updateData() {
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val wordsData = wordsNetworking.getWordsData() ?: return@launch
            isInitialized = true
            val subscriptionData = paywallService.getSubscriptionData()
            val isSubscribed = subscriptionData.isSubscribed

            wordsOffsets = wordsData.offsets
            unspeakableWordsCount = wordsData.unspeakableWordsCount
            totalCompleted = wordsData.totalCompleted
            totalTodayCompleted = wordsData.totalTodayCompleted
            totalInProgress = wordsData.totalInProgress
            totalTodayInProgress = wordsData.totalTodayInProgress
            practiceAvailable = wordsData.practiceAvailable
            secondsNextPractice = wordsData.secondsNextPractice
            isVocabularyTestCompleted = wordsData.isVocabularyTestCompleted

            val achievements = wordsData.achievements.mapIndexed { i, it ->  it.toAchievementItem(i+1) }
            val categories = wordsData.categories.map { WordsCategory(it, isSubscribed) }
            val favoritesPack = WordsPack(wordsData.favoritesPack)
            val userPacks = listOf(favoritesPack) + wordsData.userPacks.map { WordsPack(it) }

            withContext(Dispatchers.Main) {
                presenter.presentAchievements(achievements)
                presentMyWordsScreen()
                presenter.presentUserPacks(userPacks)
                presenter.presentWordsCategories(categories)
                if (!isVocabularyTestCompleted &&
                    !localStorage.getIsVocabularyTestStarted(user.id)
                ) {
                    presenter.presentVocabularyTestInvitation(true)
                    presenter.presentLoaderState(false)
                } else {
                    showTooltips()
                    presenter.presentLoaderState(false)
                }
            }
        }
    }

    private fun showTooltips(): Job {
        return launch(Dispatchers.Main) {
            var showStartButtonTooltip = false
            if (!localStorage.getWordsStartButtonTooltipShown(user.id)) {
                localStorage.setWordsStartButtonTooltipShown(user.id, true)
                showStartButtonTooltip = true
            }
            var showInProgressTooltips = false
            if (totalInProgress > 0 && !localStorage.getWordsInProgressTooltipsShown(user.id)) {
                localStorage.setWordsInProgressTooltipsShown(user.id, true)
                showInProgressTooltips = true
            }
            var showLearnedTooltips = false
            if (totalCompleted > 0 && !localStorage.getWordsLearnedTooltipsShown(user.id)) {
                localStorage.setWordsLearnedTooltipsShown(user.id, true)
                showLearnedTooltips = true
            }
            if (showStartButtonTooltip) {
                presenter.presentStartButtonTooltip()
            }
            if (showInProgressTooltips) {
                presenter.presentInProgressTooltips()
            }
            if (showLearnedTooltips) {
                presenter.presentLearnedTooltip()
            }
        }
    }

    private fun presentMyWordsScreen() {
        val millisUntilPractice = (secondsNextPractice * 1000) - System.currentTimeMillis()
        presenter.presentLearnedCount(totalCompleted, totalTodayCompleted)
        presenter.presentInProgressCount(totalInProgress, totalTodayInProgress)
        presenter.presentStartButton(practiceAvailable, millisUntilPractice)
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressDeferred = async { profileNetworking.getAchievementsProgress() }
            val leaderboardResultDeferred = async { leaderboardNetworking.checkLeaderboardResult() }
            val achievementsProgress = achievementsProgressDeferred.await() ?: return@launch
            val leaderboardResult = leaderboardResultDeferred.await()
            val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
            withContext(Dispatchers.Main) {
                achievementsProgress.currentStreak?.let { presenter.presentStreakDayCompleted(it) }
                for (achievementItem in earnedAwards) {
                    presenter.presentAchievement(achievementItem, true)
                    mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                        Source.WORDS,
                        achievementItem.kind,
                        achievementItem.level,
                    )
                }
            }
            val resultData = leaderboardResult?.data ?: return@launch
            withContext(Dispatchers.Main) {
                presenter.presentLeaderboardResult(LeaderboardResultData(resultData))
            }
        }
    }

    override fun requestProfile() {
        presenter.presentProfile()
    }

    override fun openAchievement(item: AchievementItem) {
        if (item.state == AchievementState.COMPLETED) {
            presenter.presentAchievement(item, false)
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.WORDS, item.kind, item.level)
        }
    }

    override fun wordsTimerFinished() {
        practiceAvailable = true
        presenter.presentStartButton(true, 0L)
    }

    override fun requestWordsCountModal() {
        val isSubscribed = paywallService.getCurrentPaywallInfo()?.isSubscribed == true
        val items = listOf(2, 4, 8, 12, 16).map { count ->
            WordsCountItem(
                available = count == 2 || isSubscribed,
                count = count,
                selected = count == unspeakableWordsCount,
            )
        }
        presenter.presentWordsCountModal(items)
    }

    override fun requestWordsCount(selectedWordsCount: WordsCountItem) {
        if (selectedWordsCount.count == unspeakableWordsCount) return
        if (selectedWordsCount.available) {
            launch(Dispatchers.IO) {
                val saved = wordsNetworking.saveDailyWordsCount(selectedWordsCount.count)
                if (saved == true) {
                    updateWordsProgress()
                    mixpanelAnalytics.WORDS_CHANGE_DAILY(getDifficultyForAnalytics(), unspeakableWordsCount)
                }
            }
        } else {
            presenter.presentPaywall(Source.WORDS)
        }
    }

    private suspend fun updateWordsProgress() {
        val response = wordsNetworking.getWordsUpdateData() as? WordsUpdateDataResponse ?: return
        wordsOffsets = response.offsets
        unspeakableWordsCount = response.unspeakableWordsCount
        totalCompleted = response.totalCompleted
        totalTodayCompleted = response.totalTodayCompleted
        totalInProgress = response.totalInProgress
        totalTodayInProgress = response.totalTodayInProgress
        withContext(Dispatchers.Main) {
            presentMyWordsScreen()
        }
    }

    override fun requestWordsBuiltInPack(item: WordsPack) {
        if (item.isAvailable) {
            mixpanelAnalytics.WORDS_VIEW_PACK(item.title)
            presenter.presentWordsList(
                WordsCollectionKind.PACKS,
                item.id,
                item.title,
                item.cover,
                item.emoji,
                getDifficultyForAnalytics(),
                unspeakableWordsCount,
            )
        } else {
            presenter.presentPaywall(Source.WORDS)
        }
    }

    override fun requestWordsUserPack(item: WordsPack) {
        when (item.wordsCollectionKind) {
            WordsCollectionKind.FAVORITES -> presenter.presentWordsList(
                WordsCollectionKind.FAVORITES,
                0,
                "",
                "",
                "",
                getDifficultyForAnalytics(),
                unspeakableWordsCount,
            )
            WordsCollectionKind.USER_PACKS -> presenter.presentWordsList(
                WordsCollectionKind.USER_PACKS,
                item.id,
                item.title,
                item.cover,
                item.emoji,
                getDifficultyForAnalytics(),
                unspeakableWordsCount,
            )
            else -> Unit
        }
    }

    override fun requestLearnedWordsList() {
        mixpanelAnalytics.WORDS_VIEW_LEARNED()
        presenter.presentWordsList(
            WordsCollectionKind.COMPLETED,
            0,
            "",
            "",
            "",
            getDifficultyForAnalytics(),
            unspeakableWordsCount,
        )
    }

    override fun requestInProgressWordsList() {
        mixpanelAnalytics.WORDS_VIEW_IN_PROGRESS_LIST()
        presenter.presentWordsList(
            WordsCollectionKind.IN_PROGRESS,
            0,
            "",
            "",
            "",
            getDifficultyForAnalytics(),
            unspeakableWordsCount,
        )
    }

    override fun requestWordsToLearn() {
        if (practiceAvailable) {
            if (isVocabularyTestCompleted) {
                presenter.presentWordsToLearn(false)
            } else {
                requestVocabularyTest(true)
            }
        } else {
            presenter.presentPaywall(Source.WORDS)
        }
    }

    override fun requestWordsToLearnAfterTest() {
        if (practiceAvailable) {
            presenter.presentWordsToLearn(false)
        } else {
            presenter.presentPaywall(Source.WORDS)
        }
    }

    override fun requestAlreadyLearnedWordsPractice() {
        presenter.presentWordsPractice(
            WordsCollectionKind.COMPLETED,
            emptyList(),
            getDifficultyForAnalytics(),
            unspeakableWordsCount,
        )
    }

    override fun requestSelectedWordsPractice(selectedWords: List<Int>, launchedFromWidget: Boolean) {
        if (launchedFromWidget && !practiceAvailable) {
            presenter.presentWordsAddedNotification()
        } else {
            presenter.presentWordsPractice(
                WordsCollectionKind.DEFAULT,
                selectedWords,
                getDifficultyForAnalytics(),
                unspeakableWordsCount,
            )
        }
    }

    private fun getDifficultyForAnalytics(): String {
        return wordsOffsets.firstOrNull { it.isCurrent }?.analyticsDifficulty.orEmpty()
    }

    override fun requestFeedback(words: List<Int>) {
        feedbackRequested = true
        feedbackWords = words
    }

    override fun sendFiveStarRateResult(result: Int) {
        launch(Dispatchers.IO) {
            val data = UnspeakableItemFeedbackRequestData(
                appName = "Lola Speak",
                appVersion = BuildConfig.VERSION_NAME,
                pack = null,
                platform = "ANDROID",
                rate = result,
                words = feedbackWords,
            )
            wordsNetworking.sendUnspeakableItemFeedback(data)
        }
        trackPracticeRateEvent(result)
    }

    override fun sendFiveStarRateSkip() {
        trackPracticeRateEvent(null)
    }

    private fun trackPracticeRateEvent(rate: Int?) {
        launch(Dispatchers.IO) {
            internalAnalyticsV2.practiceRate(PracticeRateSource.WORDS, rate, 0, "")
        }
    }

    override fun requestVocabularyTest(startPracticeAfter: Boolean) {
        localStorage.setIsVocabularyTestStarted(user.id, true)
        presenter.presentLanguageTest(startPracticeAfter)
    }

    override fun closeVocabularyTestInvitation() {
        presenter.presentVocabularyTestInvitation(false)
    }

    override fun trackDailyWordsWidgetModalResult(result: Boolean) {
        if (result) {
            mixpanelAnalytics.WIDGET_ADD(Source.WORDS)
        } else {
            mixpanelAnalytics.WIDGET_SKIP(Source.WORDS)
        }
    }

    override fun requestWordsCollectionList() {
        presenter.presentWordsCollectionList()
    }

    override fun requestWordsCollectionAdd() {
        presenter.presentWordsCollectionAdd()
    }

    override fun requestPaywallFromBadge() {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }

    override fun requestGiftPurchaseScreen() {
        presenter.presentGiftPurchaseScreen()
    }

    private fun WordsAchievement.toAchievementItem(level: Int): AchievementItem {
        return AchievementItem(
            kind = AchievementKind.UNSPEAKABLE,
            state = AchievementState.parse(state),
            image = image.orEmpty(),
            bigImage = bigImage.orEmpty(),
            shareImage = shareImage.orEmpty(),
            completedAmount = completedAmount,
            inProgressAmount = inProgressAmount,
            totalAmount = totalAmount,
            level = level,
        )
    }
}
