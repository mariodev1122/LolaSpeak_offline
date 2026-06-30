package com.lolaspeak.lolaspeak.modules.freespeakingreward.router

import android.app.Activity
import android.content.Intent
import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class FreeSpeakingRewardRouter(
    private val activity: WeakReference<FreeSpeakingRewardActivity>,
) : FreeSpeakingRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun closeAndTryAgain() {
        val intent = Intent().putExtra("TRY_AGAIN_EXTRA", true)
        activity.get()?.let { freeSpeakingRewardActivity ->
            freeSpeakingRewardActivity.setResult(Activity.RESULT_OK, intent)
            freeSpeakingRewardActivity.finish()
        }
    }

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_REWARD_SCREEN)
        activity.get()?.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val intent = Intent(activity.get(), WinbackOfferActivity::class.java)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_REWARD_SCREEN)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        activity.get()?.startActivity(intent)
    }
}
