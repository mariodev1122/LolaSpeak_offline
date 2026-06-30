package com.lolaspeak.lolaspeak.modules.grammarreward.router

import android.app.Activity
import android.content.Intent
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity
import java.lang.ref.WeakReference

class GrammarRewardRouter(
    private val activity: WeakReference<GrammarRewardActivity>,
) : GrammarRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun closeAndTryAgain() {
        val intent = Intent().putExtra("TRY_AGAIN_EXTRA", true)
        activity.get()?.let { grammarRewardActivity ->
            grammarRewardActivity.setResult(Activity.RESULT_OK, intent)
            grammarRewardActivity.finish()
        }
    }

    override fun closeAndNextPractice() {
        val intent = Intent().putExtra("NEXT_PRACTICE_EXTRA", true)
        activity.get()?.let { grammarRewardActivity ->
            grammarRewardActivity.setResult(Activity.RESULT_OK, intent)
            grammarRewardActivity.finish()
        }
    }
}
