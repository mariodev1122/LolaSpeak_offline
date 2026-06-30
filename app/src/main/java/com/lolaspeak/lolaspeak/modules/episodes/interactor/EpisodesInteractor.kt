package com.lolaspeak.lolaspeak.modules.episodes.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworkingInput
import com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EpisodesInteractor(
    private val networking: EpisodesNetworkingInput,
    private val presenter: EpisodesPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput,
    private val courseId: Int,
) : EpisodesInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var course: CourseData? = null
    private var hasOscar: Boolean = false
    private var initializationJob: Job? = null

    override fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val courseData = networking.getCourse(courseId) as? CourseData
            course = courseData
            if (courseData != null) {
                mixpanelAnalytics.SPEAK_EXPERIENCES_EPISODE_LIST(courseId)
                withContext(Dispatchers.Main) {
                    presenter.presentInitialData(courseData)
                    showOscarModal()
                }
            }
        }
    }

    private fun showOscarModal() {
        val episodes = course?.episodes.orEmpty()
        val oscarCount = episodes.count { episode ->
            (episode.progress?.oscarQuality ?: 0f) >= 80f
        }
        val tipsUnlocked = episodes.any { episode ->
            (episode.progress?.tipsPassed ?: 0) > 0 ||
                (episode.progress != null && episode.tipsCount == 0)
        }
        val alreadyShown = if (oscarCount > 0) {
            localStorage.getOscarProgressShown(user.id).also {
                localStorage.setOscarProgressShown(user.id, true)
            }
        } else if (tipsUnlocked) {
            localStorage.getOscarUnlockedShown(user.id).also {
                localStorage.setOscarUnlockedShown(user.id, true)
            }
        } else {
            true
        }
        presenter.presentOscarModal(
            tipsUnlocked,
            oscarCount,
            episodes.size,
            hasOscar,
            alreadyShown,
        )
    }

    override fun requestCloseActivity() {
        presenter.closeActivity()
    }

    override fun requestOpenEpisodeInfo(position: Int) {
        val episode = course?.episodes?.getOrNull(position) ?: return
        presenter.presentEpisodeInfo(episode.id)
    }

    override fun requestPaywall(source: Source, episodeName: String) {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType ?: PaywallType.NONE
        if (paywallType == PaywallType.NONE) return
        if (paywallType == PaywallType.WINBACK_OFFER) {
            presenter.presentWinbackOffer(source, episodeName)
        } else {
            presenter.presentPaywall(source, episodeName)
        }
    }

    override fun showMoreAboutCourseIfNeeded() {
        if (!localStorage.getMoreAboutCourseShown(user.id, courseId.toString())) {
            localStorage.setMoreAboutCourseShown(user.id, courseId.toString(), true)
            requestMoreAboutCourseActivity()
            launch(Dispatchers.Main) {
                delay(1000)
                presenter.presentLoaderState(false)
            }
        } else {
            presenter.presentLoaderState(false)
        }
    }

    override fun requestMoreAboutCourseActivity() {
        course?.let { presenter.presentMoreAboutCourseActivity(it) }
    }

    override fun requestLoscarAward() {
        val courseData = course ?: return
        presenter.presentLoscarAward(
            AchievementItem(
                kind = AchievementKind.LOSCAR_AWARDS,
                image = courseData.courseTitleImage_190_80.orEmpty(),
                shareImage = courseData.shareImage.orEmpty(),
                courseId = courseData.id,
            ),
        )
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_LOSCAR(Source.EPISODE_LIST, courseData.title)
    }
}
