package com.lolaspeak.lolaspeak.modules.readingchatreward.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import android.app.Activity
import java.lang.ref.WeakReference

class ReadingChatRewardPresenter(
    private val activity: WeakReference<ReadingChatRewardActivityInput>,
) : ReadingChatRewardPresenterInput {

    override fun presentTitle(quality: Int) {
        val input = activity.get() as? Activity ?: return
        val arrayRes = if (quality >= 80) R.array.episode_info_practice_success else R.array.episode_info_practice_failure
        val title = StringRandomizer.getRandom(input.resources.getStringArray(arrayRes))
        activity.get()?.displayTitle(title)
    }

    override fun presentQuality(quality: Int) {
        activity.get()?.displayQuality(quality)
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentTryAgain() {
        activity.get()?.displayTryAgain()
    }

    override fun stopProgressAudio() {
        activity.get()?.stopProgressAudio()
    }

    override fun presentProgressCompletedAudio() {
        activity.get()?.playProgressCompletedAudio()
    }

    override fun presentFiveStarRateModal() {
        activity.get()?.displayFiveStarRateModal()
    }

    override fun presentFeedbackScreen(rate: Int, itemId: Int, containerId: Int?, feedbackKind: FeedbackKind, reasons: Array<UserComplaintReason>) {
        val boxedContainerId = containerId?.let { java.lang.Integer(it) }
        activity.get()?.displayFeedbackScreen(rate, itemId, boxedContainerId as java.lang.Integer, feedbackKind, reasons)
    }

    override fun presentGratitudeBanner() {
        activity.get()?.displayGratitudeBanner()
    }

    override fun presentContinueButton() {
        activity.get()?.displayContinueButton()
    }

    override fun presentRepeatWithGuidedSpeaking() {
        activity.get()?.displayRepeatWithGuidedSpeaking()
    }

    override fun presentGuidedSpeakingButtons() {
        activity.get()?.displayGuidedSpeakingButtons()
    }

}
