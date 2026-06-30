package com.lolaspeak.lolaspeak.modules.readingchatreward.router

import android.app.Activity
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import java.lang.ref.WeakReference

class ReadingChatRewardRouter(
    private val activity: WeakReference<ReadingChatRewardActivity>,
) : ReadingChatRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun closeAndTryAgain() {
        val intent = Intent().apply {
            putExtra("TRY_AGAIN_EXTRA", true)
        }
        activity.get()?.setResult(Activity.RESULT_OK, intent)
        activity.get()?.finish()
    }

    override fun closeRepeatWithGuidedSpeaking() {
        val intent = Intent().apply {
            putExtra(ReadingChatRewardActivity.TRY_GUIDED_EXTRA, true)
        }
        activity.get()?.setResult(Activity.RESULT_OK, intent)
        activity.get()?.finish()
    }

    override fun openFeedbackScreen(
        launcher: ActivityResultLauncher<Intent>,
        rate: Int,
        itemId: Int,
        containerId: Integer,
        feedbackKind: FeedbackKind,
        reasons: Array<UserComplaintReason>,
    ) {
        activity.get()?.let { readingChatRewardActivity ->
            val intent = Intent(readingChatRewardActivity, UniversalFeedbackActivity::class.java).apply {
                putExtra(UniversalFeedbackActivity.RATE_EXTRA, rate)
                putExtra(UniversalFeedbackActivity.ITEM_ID_EXTRA, itemId)
                putExtra(UniversalFeedbackActivity.FEEDBACK_SOURCE_EXTRA, feedbackKind)
                putExtra(UniversalFeedbackActivity.REASONS_EXTRA, reasons)
                containerId?.let {
                    putExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA, it)
                }
            }
            launcher.launch(intent)
        }
    }
}
