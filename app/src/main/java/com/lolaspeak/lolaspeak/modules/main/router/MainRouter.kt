package com.lolaspeak.lolaspeak.modules.main.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.modules.main.components.GiftForYouModal
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class MainRouter(
    private val activity: WeakReference<MainActivity>,
) : MainRouterInput {

    override fun openLanguageActivity() {
        activity.get()?.let { mainActivity ->
            mainActivity.finishAffinity()
            val intent = Intent(mainActivity, LanguagesActivity::class.java).apply {
                putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
            }
            mainActivity.startActivity(intent)
            mainActivity.overridePendingTransition(0, 0)
        }
    }

    override fun openGetStartedActivity() {
        activity.get()?.let { mainActivity ->
            mainActivity.finishAffinity()
            mainActivity.startActivity(Intent(mainActivity, GetStartedActivity::class.java))
            mainActivity.overridePendingTransition(0, 0)
        }
    }

    override fun openOnboardingActivity() {
        activity.get()?.let { mainActivity ->
            mainActivity.startActivity(Intent(mainActivity, OnboardingActivity::class.java))
            mainActivity.overridePendingTransition(0, 0)
        }
    }

    override fun openFirstLaunchActivity() {
        activity.get()?.let { mainActivity ->
            mainActivity.startActivity(Intent(mainActivity, FirstLaunchActivity::class.java))
            mainActivity.overridePendingTransition(0, 0)
        }
    }

    override fun openPaywall(source: Source) {
        activity.get()?.let { mainActivity ->
            val intent = Intent(mainActivity, PaywallActivity::class.java).apply {
                putExtra("ACTIVITY_SOURCE_EXTRA", source)
            }
            mainActivity.startActivity(intent)
        }
    }

    override fun openWinbackOffer(source: Source, isFirstOffer: Boolean) {
        activity.get()?.let { mainActivity ->
            val intent = Intent(mainActivity, WinbackOfferActivity::class.java).apply {
                putExtra("ACTIVITY_SOURCE_EXTRA", source)
                putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, isFirstOffer)
            }
            mainActivity.startActivity(intent)
        }
    }

    override fun openGiftForYouModal(source: Source) {
        activity.get()?.let { mainActivity ->
            GiftForYouModal.INSTANCE.newInstance(source)
                .show(mainActivity.supportFragmentManager, GiftForYouModal.TAG)
        }
    }

    override fun openProfileStreak() {
        activity.get()?.let { mainActivity ->
            val intent = Intent(mainActivity, ProfileActivity::class.java).apply {
                putExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, true)
            }
            mainActivity.startActivity(intent)
        }
    }

    override fun restartMainActivity() {
        activity.get()?.let { mainActivity ->
            mainActivity.finishAffinity()
            try {
                val launchIntent = mainActivity.packageManager
                    ?.getLaunchIntentForPackage(mainActivity.packageName)
                if (launchIntent != null) {
                    mainActivity.startActivity(launchIntent)
                }
            } catch (_: Exception) {
            }
        }
    }

    override fun openGiftPurchaseScreen() {
        val intent = Intent(activity.get(), GiftPurchaseActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.GIFT_BADGE)
        }
        activity.get()?.startActivity(intent)
    }
}
