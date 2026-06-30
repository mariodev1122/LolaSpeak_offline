package com.lolaspeak.lolaspeak.modules.profile.interactor

import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.progress.Achievement
import com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.Locale
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProfileInteractor(
    private val presenter: ProfilePresenterInput,
    private val localStorage: LocalStorageInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val paywallService: PaywallServiceInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val scrollToStreak: Boolean,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
) : ProfileInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var leaderboardButtonsData: LeaderboardButtonsData = LeaderboardButtonsData()
    private var currentStreakCount: Int = 0
    private var lastAvailableIconNumber: Int = -1
    private var initializationJob: Job? = null
    private var isInitialized: Boolean = false

    private val isAnonymousUser: Boolean
        get() = localStorage.getReviewAccountEmail().isEmpty() && user.email.isEmpty()

    override fun initialize() {
        mixpanelAnalytics.PROGRESS_VIEW()
        presenter.presentLoginButtons(isAnonymousUser)
        if (scrollToStreak) {
            presenter.presentScrollToStreak()
        }
    }

    override fun onResume() {
        updateData()
        checkNewAchievements()
    }

    private fun updateData() {
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            trackCurrentActivityTime()
            coroutineScope {
                val subscriptionDeferred = async {
                    paywallService.getSubscriptionData() as? SubscriptionData
                }
                val progressDeferred = async {
                    profileNetworking.getProgressData() as? ProgressData
                }
                val leaderboardDeferred = async {
                    leaderboardNetworking.getLeaderboardMyXp() as? LeaderboardMyXpResponse
                }
                val isSubscribed = subscriptionDeferred.await()?.isSubscribed == true
                val progressData = progressDeferred.await()
                val leaderboardMyXp = leaderboardDeferred.await()
                if (progressData != null) {
                    val showHallOfFameCarousel = !isInitialized
                    isInitialized = true
                    currentStreakCount = progressData.currentStreaksCount
                    lastAvailableIconNumber = progressData.lastAvailableIconNumber?.toInt() ?: -1
                    if (leaderboardMyXp != null) {
                        leaderboardButtonsData = LeaderboardButtonsData(leaderboardMyXp)
                    }
                    withContext(Dispatchers.Main) {
                        updateProfileUI(progressData, isSubscribed, showHallOfFameCarousel)
                        presenter.presentLoaderState(false)
                    }
                }
            }
        }
    }

    private suspend fun trackCurrentActivityTime() {
        val secondsDivisor = 1000L
        val currentTimeMillis = (
            (System.currentTimeMillis() / secondsDivisor) - localStorage.getUserSessionStartTime()
            ).toInt()
        if (currentTimeMillis != 0) {
            localStorage.setUserSessionDuration(0)
            localStorage.setUserSessionStartTime(System.currentTimeMillis() / secondsDivisor)
            profileNetworking.increaseActivityTime(ActivityTimeResponseData(currentTimeMillis))
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressData =
                profileNetworking.getAchievementsProgress() as? com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
                    ?: return@launch
            val earnedAwards = achievementsProgressData.completed.map { AchievementItem(it) }
            withContext(Dispatchers.Main) {
                achievementsProgressData.currentStreak?.let { streak ->
                    presenter.presentStreakDayCompleted(streak)
                }
                for (achievementItem in earnedAwards) {
                    presenter.presentAchievement(achievementItem, true)
                    mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                        Source.PROFILE,
                        achievementItem.kind,
                        achievementItem.level,
                    )
                }
            }
        }
    }

    private fun updateProfileUI(
        progressData: ProgressData,
        isSubscribed: Boolean,
        showHallOfFameCarousel: Boolean,
    ) {
        presenter.presentLeaderboardButtons(leaderboardButtonsData)
        presenter.presentLoginButtons(isAnonymousUser)
        presenter.presentUserStreak(
            progressData.currentStreaksCount,
            progressData.numberOfFreezes,
            progressData.streaks,
            progressData.challengeStreaksDays,
            progressData.challengeStreaksProgress,
        )
        presenter.presentActivityTime(progressData.activityTime)
        presenter.presentWordsSpoken(progressData.totalWords)
        if (AppIconSelectorHelper.INSTANCE.getAvailableIcons(lastAvailableIconNumber).isEmpty()) {
            presenter.presentUserStreakIconButtonHide()
        } else {
            requestCurrentIconUpdate()
        }
        if (showHallOfFameCarousel) {
            val achievements = progressData.achievements
            val carouselItems = buildList {
                addAll(getAchievementItems(AchievementKind.LORD_OF_TIME, achievements.lordOfTime))
                addAll(getAchievementItems(AchievementKind.PRONUNCIATION_GURU, achievements.pronunciationGuru))
                addAll(getAchievementItems(AchievementKind.SPEAKING_MASTER, achievements.speakingMaster))
                addAll(getAchievementItems(AchievementKind.STREAKS_POWER, achievements.streakPower))
            }.sortedBy { item ->
                when (item.state) {
                    AchievementState.COMPLETED -> 0
                    AchievementState.STARTED -> 1
                    AchievementState.LOCKED -> 2
                }
            }
            presenter.presentHallOfFameCarousel(carouselItems)
        }
        presenter.presentYourSubscription(isSubscribed)
    }

    private fun getAchievementItems(kind: AchievementKind, achievements: List<Achievement>): List<AchievementItem> {
        return achievements.mapIndexed { index, achievement ->
            AchievementItem(
                kind = kind,
                state = AchievementState.parse(achievement.state),
                image = achievement.image.orEmpty(),
                bigImage = achievement.bigImage.orEmpty(),
                shareImage = achievement.shareImage.orEmpty(),
                currentAmount = achievement.amount,
                completedAmount = 0,
                inProgressAmount = 0,
                totalAmount = achievement.totalAmount,
                level = index + 1,
                courseId = 0,
                isSeeMoreItem = false,
            )
        }
    }

    override fun openSettings() {
        presenter.presentSettings()
    }

    override fun requestShareStreak() {
        presenter.presentShareStreak(currentStreakCount)
    }

    override fun requestChangeIcon() {
        presenter.presentIconChangeModal(lastAvailableIconNumber)
    }

    override fun requestCurrentIconUpdate() {
        presenter.presentUserStreakIconButtonShow(
            AppIconSelectorHelper.INSTANCE.getIconData(localStorage.getCurrentIconId()).iconResource,
        )
    }

    override fun requestClose() {
        presenter.presentClose()
    }

    override fun requestLeaderboard() {
        mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.PROFILE)
        presenter.presentLeaderboard()
    }

    override fun requestCompetitionStart() {
        mixpanelAnalytics.LEADERBOARD_JOIN_VIEW(LeaderboardSource.PROFILE)
        presenter.presentCompetitionStart()
    }

    override fun requestLeaderboardUserEdit() {
        presenter.presentLeaderboardUserEdit(
            leaderboardButtonsData.avatar,
            leaderboardButtonsData.username,
        )
    }

    override fun requestAuthorization(email: String, packageName: String) {
        if (!ValidationHelper.INSTANCE.isValidEmail(email)) return
        presenter.presentLoginButtonEnabled(false)
        val trimmedEmail = email.trim().lowercase(Locale.ROOT)
        val reviewAccount = (remoteConfigService as RemoteConfigService)
            .getReviewAccounts()
            .firstOrNull { account ->
                account.email.lowercase(Locale.ROOT) == trimmedEmail
            }
        if (reviewAccount != null) {
            localStorage.setReviewAccountEmail(reviewAccount.email)
            presenter.presentMainActivity(false)
            return
        }
        user.sendSignInLink(
            email,
            packageName,
            object : UserInput.AuthorizationCallback {
                override fun success() {
                    localStorage.setEmailLinkAuthorization(email)
                    presenter.presentLoginButtonEnabled(true)
                    presenter.presentSuccessEmailSent(email)
                    launch(Dispatchers.IO) {
                        internalAnalyticsV2.signInTry(email)
                    }
                }

                override fun failure(e: Exception) {
                    presenter.presentLoginButtonEnabled(true)
                }
            },
        )
    }

    override fun requestHallOfFame() {
        presenter.presentHallOfFame()
    }

    override fun requestAchievement(item: AchievementItem) {
        if (item.state == AchievementState.COMPLETED) {
            presenter.presentAchievement(item, false)
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.HALL_OF_FAME, item.kind, item.level)
        }
    }

    override fun requestYoutube() {
        presenter.presentYoutube()
    }

    override fun requestTiktok() {
        presenter.presentTiktok()
    }

    override fun requestFacebook() {
        presenter.presentFacebook()
    }

    override fun requestInstagram() {
        presenter.presentInstagram()
    }

    override fun requestPaywall() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType ?: PaywallType.NONE
        if (paywallType == PaywallType.NONE) return
        if (paywallType == PaywallType.WINBACK_OFFER) {
            presenter.presentWinbackOffer()
        } else {
            presenter.presentPaywall()
        }
    }
}
