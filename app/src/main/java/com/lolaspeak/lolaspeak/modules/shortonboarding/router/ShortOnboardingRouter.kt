package com.lolaspeak.lolaspeak.modules.shortonboarding.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class ShortOnboardingRouter(
    private val activity: WeakReference<ShortOnboardingActivity>,
) : ShortOnboardingRouterInput {

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.SHORT_ONBOARDING)
        }
        activity.get()?.startActivity(intent)
        activity.get()?.finish()
    }

    override fun openLanguagesActivity() {
        activity.get()?.let { shortOnboardingActivity ->
            val intent = Intent(shortOnboardingActivity, LanguagesActivity::class.java).apply {
                putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
            }
            shortOnboardingActivity.startActivity(intent)
            shortOnboardingActivity.finish()
        }
    }
}
