package com.lolaspeak.lolaspeak.modules.reward.router

import android.app.Activity
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class RewardRouter(
    private val activity: WeakReference<RewardActivity>,
) : RewardRouterInput {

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

    override fun openPronunciation(launcher: ActivityResultLauncher<Intent>, episodeId: Int) {
        activity.get()?.let { rewardActivity ->
            val intent = Intent(rewardActivity, PronunciationActivity::class.java).apply {
                putExtra("EPISODE_ID_EXTRA", episodeId)
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.REWARD_SCREEN)
            }
            launcher.launch(intent)
        }
    }
}
