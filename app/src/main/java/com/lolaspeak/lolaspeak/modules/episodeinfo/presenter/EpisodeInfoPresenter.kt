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
        val items = mutableListOf<EpisodeInfoItem>()
        val progress = episode.progress
        val trainingQuality = progress?.trainingQuality
        val tipsCount = episode.tipsCount
        val tipsPassed = progress?.tipsPassed?.toInt() ?: 0
        val oscarQuality = progress?.oscarQuality?.toFloat() ?: -1f

        val trainingState = when {
            trainingQuality == null || trainingQuality == 0f -> EpisodeInfoItem.ButtonState.ACTIVE
            else -> EpisodeInfoItem.ButtonState.COMPLETED
        }
        items.add(
            EpisodeInfoItem(
                type = EpisodeInfoItem.ButtonType.TRAINING,
                state = trainingState,
                percent = trainingQuality?.toInt(),
            ),
        )

        val pronunciationState = when {
            trainingQuality == null || trainingQuality == 0f -> EpisodeInfoItem.ButtonState.DISABLED
            trainingQuality > 0f -> EpisodeInfoItem.ButtonState.COMPLETED
            else -> EpisodeInfoItem.ButtonState.ENABLED
        }
        val pronunciationItem = EpisodeInfoItem(
            type = EpisodeInfoItem.ButtonType.PRONUNCIATION,
            state = pronunciationState,
            percent = progress?.pronunciationQuality?.let { kotlin.math.round(it).toInt() },
        )
        items.add(pronunciationItem)

        if (tipsCount > 0) {
            val tipsState = when {
                trainingQuality == null || trainingQuality == 0f -> EpisodeInfoItem.ButtonState.DISABLED
                tipsPassed >= tipsCount -> EpisodeInfoItem.ButtonState.COMPLETED
                else -> EpisodeInfoItem.ButtonState.ACTIVE
            }
            items.add(
                EpisodeInfoItem(
                    type = EpisodeInfoItem.ButtonType.TIPS,
                    state = tipsState,
                    tipsCount = tipsCount,
                    tipsWithProgress = tipsPassed,
                ),
            )
        }

        val actionState = when {
            oscarQuality > 0f -> {
                if (pronunciationItem.state == EpisodeInfoItem.ButtonState.ENABLED) {
                    pronunciationItem.state = EpisodeInfoItem.ButtonState.ACTIVE
                }
                EpisodeInfoItem.ButtonState.COMPLETED
            }
            tipsPassed <= 0 -> {
                if (tipsCount == 0 && (trainingQuality ?: 0f) > 0f) {
                    EpisodeInfoItem.ButtonState.ACTIVE
                } else {
                    EpisodeInfoItem.ButtonState.DISABLED
                }
            }
            else -> EpisodeInfoItem.ButtonState.ACTIVE
        }
        items.add(
            EpisodeInfoItem(
                type = EpisodeInfoItem.ButtonType.ACTION,
                state = actionState,
                percent = progress?.oscarQuality?.toInt(),
            ),
        )

        if (!progress?.segmentsProgress.isNullOrEmpty()) {
            items.add(
                EpisodeInfoItem(
                    type = EpisodeInfoItem.ButtonType.RECORDING,
                    state = EpisodeInfoItem.ButtonState.ENABLED,
                ),
            )
        }

        items.forEachIndexed { index, item ->
            if (index > 0) {
                item.prevItemState = items[index - 1].state
            }
            if (index < items.size - 1) {
                item.nextItemState = items[index + 1].state
            }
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
