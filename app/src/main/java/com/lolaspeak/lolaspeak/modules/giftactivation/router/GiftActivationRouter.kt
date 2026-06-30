package com.lolaspeak.lolaspeak.modules.giftactivation.router

import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity
import java.lang.ref.WeakReference

class GiftActivationRouter(
    private val activity: WeakReference<GiftActivationActivity>,
) : GiftActivationRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openMainActivity() {
        activity.get()?.let { giftActivationActivity ->
            giftActivationActivity.finishAffinity()
            try {
                val launchIntent = giftActivationActivity.packageManager
                    ?.getLaunchIntentForPackage(giftActivationActivity.packageName)
                if (launchIntent != null) {
                    giftActivationActivity.startActivity(launchIntent)
                }
            } catch (_: Exception) {
            }
        }
    }
}
