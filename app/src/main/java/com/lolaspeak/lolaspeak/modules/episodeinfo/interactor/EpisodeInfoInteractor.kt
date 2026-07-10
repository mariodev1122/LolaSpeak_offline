package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworkingInput
import com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EpisodeInfoInteractor(
    private val presenter: EpisodeInfoPresenterInput,
    private val episodeInfoNetworking: EpisodeInfoNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val episodeId: Int,
    private var source: Source,
) : EpisodeInfoInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var episode: EpisodeInfoData? = null
    private var initializationJob: Job? = null

    override fun onResume() {
        initialize()
        checkXpChange()
        checkNewAchievements()
        checkUserFeedbackNeeded()
    }

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val episodeData = episodeInfoNetworking.getEpisodeInfo(episodeId) as? EpisodeInfoData
            if (episodeData == null) {
                requestCloseActivity()
                return@launch
            }
            episode = episodeData
            mixpanelAnalytics.EPISODE_INFO_OPENED(
                episodeData.courseTitle,
                episodeData.name,
                source,
            )
            withContext(Dispatchers.Main) {
                presenter.presentButtons(episodeData)
            }
        }
    }

    override fun requestCloseActivity() {
        presenter.closeActivity()
    }

    override fun onPracticeRequested() {
        val episodeData = episode!!
        val practiceSource = if (source == Source.FEED_NEXT_EPISODE_BUTTON) {
            Source.FEED_NEXT_EPISODE_BUTTON
        } else {
            Source.EPISODE_INFO
        }
        presenter.presentPractice(episodeData.id, practiceSource)
    }

    override fun onOscarRequested() {
        episode?.let { presenter.presentOscar(it.id) }
    }

    override fun onTipsRequested() {
        episode?.let { presenter.presentTips(it.id) }
    }

    override fun onPronunciationRequested() {
        episode?.let { presenter.presentPronunciation(it.id) }
    }

    override fun onRecordingRequested() {
        episode?.let { presenter.presentReview(it) }
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgress =
                profileNetworking.getAchievementsProgress() as? AchievementsProgressData ?: return@launch
            val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
            withContext(Dispatchers.Main) {
                achievementsProgress.currentStreak?.let { presenter.presentStreakDayCompleted(it) }
                earnedAwards.forEach { award ->
                    presenter.presentAchievement(award)
                    mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                        Source.EPISODE_INFO,
                        award.kind,
                        award.level,
                    )
                }
            }
        }
    }

    private fun checkUserFeedbackNeeded() {
        val episodeData = episode ?: return
        if (localStorage.getCourseUserFeedbackShown(user.id, episodeData.courseId.toString())) {
            return
        }
        launch(Dispatchers.IO) {
            val courseCompletedInfo =
                episodeInfoNetworking.checkCourseIsCompleted(episodeData.courseId) as? CourseCompletedInfo
            if (courseCompletedInfo?.coursePassed == true) {
                localStorage.setCourseUserFeedbackShown(user.id, episodeData.courseId.toString(), true)
                withContext(Dispatchers.Main) {
                    presenter.presentFeedbackModal(
                        FeedbackDialogKind.FEEDBACK_COURSE,
                        episodeData.id,
                        episodeData.courseId,
                    )
                }
            }
        }
    }

    companion object {
        const val TAG = "EpisodeInfoInteractor"
    }
}
