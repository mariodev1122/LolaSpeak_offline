package com.lolaspeak.lolaspeak.modules.reward.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
import android.app.Activity
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.core.content.ContextCompat
import java.lang.ref.WeakReference

class RewardPresenter(
    private val activity: WeakReference<RewardActivityInput>,
) : RewardPresenterInput {

    override fun presentTitle(quality: Int, isOscarMode: Boolean) {
        val input = activity.get() as? Activity ?: return
        val arrayRes = when {
            quality >= 80 && isOscarMode -> R.array.episode_info_oscar_success
            quality >= 80 -> R.array.episode_info_practice_success
            isOscarMode -> R.array.episode_info_oscar_failure
            else -> R.array.episode_info_practice_failure
        }
        val title = StringRandomizer.getRandom(input.resources.getStringArray(arrayRes))
        activity.get()?.displayTitle(title)
    }

    override fun presentDescription(quality: Int, episodesCount: Int, finishedEpisodesCount: Int, animationPositionX: Double, animationPositionY: Double) {
        val input = activity.get() as? Activity ?: return
        val highlighted = if (quality >= 80) {
            input.resources.getQuantityString(R.plurals.episode_reward_oscar_success_higlighted, episodesCount, finishedEpisodesCount, episodesCount)
        } else {
            input.resources.getString(R.string.episode_reward_oscar_failure_higlighted)
        }
        val description = if (quality >= 80) {
            input.resources.getString(R.string.episode_reward_oscar_success_description, highlighted)
        } else {
            input.resources.getString(R.string.episode_reward_oscar_failure_description, highlighted)
        }
        val start = description.indexOf(highlighted)
        val end = start + highlighted.length
        val spannable = SpannableString(description)
        spannable.setSpan(ForegroundColorSpan(ContextCompat.getColor(input, R.color.interface_int01)), start, end, 33)
        if (quality < 80) {
            activity.get()?.animateNegativeScript(spannable)
        } else if (episodesCount != 0) {
            activity.get()?.displayOscarProgress((finishedEpisodesCount * 100) / episodesCount, true)
            activity.get()?.animatePositiveScript(spannable, animationPositionX, animationPositionY)
        }
    }

    override fun presentModuleAsPracticeReward() {
        activity.get()?.displayModuleAsPracticeReward()
    }

    override fun presentOscarProgress(episodesCount: Int, finishedEpisodesCount: Int) {
        if (episodesCount != 0) {
            activity.get()?.displayOscarProgress((finishedEpisodesCount * 100) / episodesCount, false)
        }
    }
    override fun presentQuality(quality: Int, isOscarMode: Boolean) {
        activity.get()?.displayQuality(quality, isOscarMode)
    }

    override fun presentPronunciationScore(score: Int) {
        activity.get()?.displayPronunciationScore(score)
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentTryAgain() {
        activity.get()?.displayTryAgain()
    }

    override fun presentCongratulationVideo() {
        val act = activity.get() as? Activity ?: return
        activity.get()?.displayTitle(act.resources.getString(R.string.episode_reward_congratulation_title))
        activity.get()?.displayCongratulationVideo()
    }

    override fun presentSmoothnessIntonationScreen(smoothness: Int, intonation: Int) {
        val smoothnessLevel = kotlin.math.ceil(smoothness / 25.0).toInt()
        val intonationLevel = kotlin.math.ceil(intonation / 25.0).toInt()
        activity.get()?.displaySmoothnessIntonationScreen(smoothnessLevel, intonationLevel)
    }

    override fun presentPronunciationScoreScreen() {
        activity.get()?.displayPronunciationScoreScreen()
    }

    override fun presentPlayExampleAudio(audio: SmoothnessIntonationAudio) {
        when (audio) {
            SmoothnessIntonationAudio.CHOPPY -> activity.get()?.displayPlayingChoppyState()
            SmoothnessIntonationAudio.FLUENT -> activity.get()?.displayPlayingFluentState()
            SmoothnessIntonationAudio.MONOTONE -> activity.get()?.displayPlayingMonotoneState()
            SmoothnessIntonationAudio.EXPRESSIVE -> activity.get()?.displayPlayingExpressiveState()
        }
    }

    override fun presentStopExampleAudio() {
        activity.get()?.displayStopExampleAudio()
    }

    override fun presentUpdatedPronunciationScoreScreen() {
        activity.get()?.displayUpdatedPronunciationScoreScreen()
    }

    override fun presentNewPronunciationScore(newScore: Int) {
        activity.get()?.displayNewPronunciationScore(newScore)
    }

    override fun presentPronunciation(episodeId: Int) {
        activity.get()?.displayPronunciation(episodeId)
    }

    override fun stopProgressAudio() {
        activity.get()?.stopProgressAudio()
    }

    override fun presentProgressCompletedAudio() {
        activity.get()?.playProgressCompletedAudio()
    }

}
