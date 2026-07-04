package com.lolaspeak.lolaspeak.modules.episodeinfo.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class EpisodeInfoPresenter(
    private val activity: WeakReference<EpisodeInfoActivityInput>,
) : EpisodeInfoPresenterInput {

    override fun presentButtons(episode: EpisodeInfoData) {
        val progress = episode.progress
        val trainingQuality = progress.trainingQuality ?: 0f
        val pronunciationQuality = progress.pronunciationQuality ?: 0f
        val oscarQuality = progress.oscarQuality ?: 0f
        val tipsPassed = progress.tipsPassed?.toInt() ?: 0
        val tipsCount = episode.tipsCount

        val trainingStarted = trainingQuality > 0f
        val trainingCompleted = trainingQuality >= 80f
        val pronunciationStarted = pronunciationQuality > 0f
        val pronunciationCompleted = pronunciationQuality >= 70f
        val tipsCompleted = tipsCount == 0 || tipsPassed >= tipsCount
        val oscarStarted = oscarQuality > 0f
        val oscarCompleted = oscarQuality >= 80f
        val showRecording = !progress.segmentsProgress.isNullOrEmpty()

        fun percent(quality: Float): Int? = quality.takeIf { it > 0f }?.toInt()

        val trainingState = when {
            trainingCompleted -> EpisodeInfoItem.ButtonState.COMPLETED
            trainingStarted -> EpisodeInfoItem.ButtonState.ENABLED
            else -> EpisodeInfoItem.ButtonState.ACTIVE
        }
        val pronunciationState = when {
            !trainingStarted -> EpisodeInfoItem.ButtonState.DISABLED
            pronunciationCompleted -> EpisodeInfoItem.ButtonState.COMPLETED
            pronunciationStarted -> EpisodeInfoItem.ButtonState.ENABLED
            trainingCompleted -> EpisodeInfoItem.ButtonState.ACTIVE
            else -> EpisodeInfoItem.ButtonState.DISABLED
        }
        val tipsState = when {
            !trainingStarted -> EpisodeInfoItem.ButtonState.DISABLED
            tipsCompleted -> EpisodeInfoItem.ButtonState.COMPLETED
            tipsCount > 0 && tipsPassed > 0 -> EpisodeInfoItem.ButtonState.ENABLED
            trainingCompleted && (tipsCount == 0 || tipsPassed == 0) -> EpisodeInfoItem.ButtonState.ACTIVE
            else -> EpisodeInfoItem.ButtonState.DISABLED
        }
        val actionState = when {
            !trainingStarted || (tipsCount > 0 && !tipsCompleted) -> EpisodeInfoItem.ButtonState.DISABLED
            oscarCompleted -> EpisodeInfoItem.ButtonState.COMPLETED
            oscarStarted -> EpisodeInfoItem.ButtonState.ENABLED
            tipsCompleted || tipsCount == 0 -> EpisodeInfoItem.ButtonState.ACTIVE
            else -> EpisodeInfoItem.ButtonState.DISABLED
        }

        val items = mutableListOf(
            EpisodeInfoItem(
                type = EpisodeInfoItem.ButtonType.TRAINING,
                state = trainingState,
                percent = percent(trainingQuality),
            ),
            EpisodeInfoItem(
                type = EpisodeInfoItem.ButtonType.PRONUNCIATION,
                state = pronunciationState,
                percent = percent(pronunciationQuality),
            ),
            EpisodeInfoItem(
                type = EpisodeInfoItem.ButtonType.TIPS,
                state = tipsState,
                tipsCount = tipsCount.takeIf { it > 0 },
                tipsWithProgress = tipsPassed.takeIf { tipsCount > 0 },
            ),
            EpisodeInfoItem(
                type = EpisodeInfoItem.ButtonType.ACTION,
                state = actionState,
                percent = percent(oscarQuality),
            ),
        )

        if (showRecording) {
            items.add(
                EpisodeInfoItem(
                    type = EpisodeInfoItem.ButtonType.RECORDING,
                    state = if (trainingStarted) {
                        EpisodeInfoItem.ButtonState.ENABLED
                    } else {
                        EpisodeInfoItem.ButtonState.DISABLED
                    },
                ),
            )
        }

        val activeIndex = items.indexOfFirst {
            it.state == EpisodeInfoItem.ButtonState.ACTIVE
        }
        if (activeIndex >= 0) {
            items.forEachIndexed { index, item ->
                if (index < activeIndex && item.state == EpisodeInfoItem.ButtonState.ENABLED) {
                    item.state = EpisodeInfoItem.ButtonState.COMPLETED
                }
            }
        }

        items.forEachIndexed { index, item ->
            item.prevItemState = items.getOrNull(index - 1)?.state
            item.nextItemState = items.getOrNull(index + 1)?.state
        }

        activity.get()?.displayButtons(episode.name, items)
    }

    override fun presentPractice(episodeId: Int, source: Source) {
        activity.get()?.displayPractice(episodeId, source)
    }

    override fun presentTips(episodeId: Int) {
        activity.get()?.displayTips(episodeId)
    }

    override fun presentOscar(episodeId: Int) {
        activity.get()?.displayOscar(episodeId)
    }

    override fun presentReview(episode: EpisodeInfoData) {
        activity.get()?.displayReview(episode)
    }

    override fun presentPronunciation(episodeId: Int) {
        activity.get()?.displayPronunciation(episodeId)
    }

    override fun presentAchievement(item: AchievementItem) {
        activity.get()?.displayAchievement(item)
    }

    override fun presentFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int) {
        activity.get()?.displayFeedbackModal(dialogKind, episodeId, courseId)
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        activity.get()?.displayStreakDayCompleted(streakProgress)
    }
}
