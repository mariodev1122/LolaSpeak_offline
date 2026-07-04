package com.lolaspeak.lolaspeak.modules.halloffame.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.progress.Achievement
import com.lolaspeak.lolaspeak.networking.model.progress.LoscarAwardItem
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HallOfFameInteractor(
    private val presenter: HallOfFamePresenterInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
) : HallOfFameInteractorInput, CoroutineScope by MainScope() {

    private var loscarAwardsItems: List<AchievementItem> = emptyList()
    private var lordOfTimeItems: List<AchievementItem> = emptyList()
    private var pronunciationGuruItems: List<AchievementItem> = emptyList()
    private var speakingMasterItems: List<AchievementItem> = emptyList()
    private var streakPowerItems: List<AchievementItem> = emptyList()
    private var initializationJob: Job? = null
    private var isInitialized = false

    override fun onResume() {
        updateData()
    }

    private fun updateData() {
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val progressData = async { profileNetworking.getProgressData() as? ProgressData }.await()
            if (progressData != null) {
                isInitialized = true
                val achievements = progressData.achievements
                loscarAwardsItems = getLoscarAwardsItems(achievements.loscarAward)
                lordOfTimeItems = getAchievementItems(AchievementKind.LORD_OF_TIME, achievements.lordOfTime)
                pronunciationGuruItems = getAchievementItems(
                    AchievementKind.PRONUNCIATION_GURU,
                    achievements.pronunciationGuru,
                )
                speakingMasterItems = getAchievementItems(
                    AchievementKind.SPEAKING_MASTER,
                    achievements.speakingMaster,
                )
                streakPowerItems = getAchievementItems(
                    AchievementKind.STREAKS_POWER,
                    achievements.streakPower,
                )
                withContext(Dispatchers.Main) {
                    presenter.presentLoscarAwards(addSeeMoreItem(loscarAwardsItems))
                    presenter.presentLordOfTime(addSeeMoreItem(lordOfTimeItems))
                    presenter.presentPronunciationGuru(addSeeMoreItem(pronunciationGuruItems))
                    presenter.presentSpeakingMaster(addSeeMoreItem(speakingMasterItems))
                    presenter.presentStreakPower(addSeeMoreItem(streakPowerItems))
                    presenter.presentLoaderState(false)
                }
            }
        }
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
                totalAmount = achievement.totalAmount,
                level = index + 1,
            )
        }
    }

    private fun addSeeMoreItem(items: List<AchievementItem>): List<AchievementItem> = items.toList()

    private fun getLoscarAwardsItems(loscarAwardItems: List<LoscarAwardItem>): List<AchievementItem> {
        return loscarAwardItems.map { loscarAwardItem ->
            AchievementItem(
                kind = AchievementKind.LOSCAR_AWARDS,
                image = loscarAwardItem.titleImage.orEmpty(),
                currentAmount = loscarAwardItem.completedEpisodesCount,
                totalAmount = loscarAwardItem.episodesCount,
                courseId = loscarAwardItem.courseId,
            )
        }
    }

    override fun openAchievement(item: AchievementItem) {
        if (item.kind == AchievementKind.LOSCAR_AWARDS) {
            presenter.presentCourse(item.courseId)
        } else if (item.state == AchievementState.COMPLETED) {
            presenter.presentAchievement(item, false)
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.HALL_OF_FAME, item.kind, item.level)
        }
    }

    override fun openAchievementList(kind: AchievementKind) {
        val list = when (kind) {
            AchievementKind.LOSCAR_AWARDS -> loscarAwardsItems
            AchievementKind.LORD_OF_TIME -> lordOfTimeItems
            AchievementKind.PRONUNCIATION_GURU -> pronunciationGuruItems
            AchievementKind.SPEAKING_MASTER -> speakingMasterItems
            AchievementKind.STREAKS_POWER -> streakPowerItems
            AchievementKind.UNSPEAKABLE -> return
        }
        presenter.presentAchievementsList(list)
    }

    override fun close() {
        presenter.close()
    }
}
