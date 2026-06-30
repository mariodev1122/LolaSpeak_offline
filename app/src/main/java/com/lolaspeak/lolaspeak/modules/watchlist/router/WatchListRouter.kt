package com.lolaspeak.lolaspeak.modules.watchlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class WatchListRouter(
    private val activity: WeakReference<WatchListActivity>,
) : WatchListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openPaywall() {
        val watchListActivity = activity.get() ?: return
        val intent = Intent(watchListActivity, PaywallActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
        }
        watchListActivity.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val watchListActivity = activity.get() ?: return
        val intent = Intent(watchListActivity, WinbackOfferActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
            putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        }
        watchListActivity.startActivity(intent)
    }

    override fun openTipsActivity(tipId: Int) {
        val watchListActivity = activity.get() ?: return
        val intent = Intent(watchListActivity, TipsActivity::class.java).apply {
            putExtra("TIP_ID_EXTRA", tipId)
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
            putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
        }
        watchListActivity.startActivity(intent)
    }

    override fun openLockedGiftContentHint() {
        val watchListActivity = activity.get() ?: return
        LockedContentHint.INSTANCE.newInstance(
            R.drawable.ic_gift_content_locked_glassy,
            R.string.screen_watch_modal_grow_your_streak,
            0,
        ).show(watchListActivity.supportFragmentManager, LockedContentHint.TAG)
    }
}
