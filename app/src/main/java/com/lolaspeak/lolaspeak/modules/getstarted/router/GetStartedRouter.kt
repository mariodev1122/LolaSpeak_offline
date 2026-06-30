package com.lolaspeak.lolaspeak.modules.getstarted.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment
import java.lang.ref.WeakReference

class GetStartedRouter(
    private val activity: WeakReference<GetStartedActivity>,
) : GetStartedRouterInput {

    override fun openLanguagesActivity() {
        activity.get()?.let { getStartedActivity ->
            val intent = Intent(getStartedActivity, LanguagesActivity::class.java)
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
            getStartedActivity.startActivity(intent)
            getStartedActivity.finish()
        }
    }

    override fun openUserLoginModal() {
        val getStartedActivity = activity.get() ?: return
        if (getStartedActivity.supportFragmentManager.findFragmentByTag(UserLoginModalFragment.TAG) != null) {
            return
        }
        UserLoginModalFragment.INSTANCE.newInstance().show(
            getStartedActivity.supportFragmentManager,
            UserLoginModalFragment.TAG,
        )
    }

    override fun openShortOnboardingActivity(
        isSubscribed: Boolean,
        freeTrialAvailable: Boolean,
        freeTrialDays: Int,
    ) {
        activity.get()?.let { getStartedActivity ->
            val intent = Intent(getStartedActivity, ShortOnboardingActivity::class.java)
            intent.putExtra(ShortOnboardingActivity.IS_SUBSCRIBED_EXTRA, isSubscribed)
            intent.putExtra(ShortOnboardingActivity.FREE_TRIAL_AVAILABLE_EXTRA, freeTrialAvailable)
            intent.putExtra(ShortOnboardingActivity.FREE_TRIAL_DAYS_EXTRA, freeTrialDays)
            getStartedActivity.startActivity(intent)
            getStartedActivity.finish()
        }
    }
}
