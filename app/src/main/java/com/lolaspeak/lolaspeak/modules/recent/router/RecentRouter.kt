package com.lolaspeak.lolaspeak.modules.recent.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class RecentRouter(
    private val activity: WeakReference<RecentActivity>,
) : RecentRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openEpisodeInfo(episodeId: Int) {
        activity.get()?.let { recentActivity ->
            val intent = Intent(recentActivity, EpisodeInfoActivity::class.java).apply {
                putExtra("EPISODE_ID_EXTRA", episodeId)
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.USER_RECENT)
            }
            recentActivity.startActivity(intent)
        }
    }

    override fun openTip(tipId: Int, tipsSource: TipsSource) {
        activity.get()?.let { recentActivity ->
            val intent = Intent(recentActivity, TipsActivity::class.java).apply {
                putExtra("TIP_ID_EXTRA", tipId)
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT)
                putExtra(TipsActivity.TIPS_SOURCE_EXTRA, tipsSource)
            }
            recentActivity.startActivity(intent)
        }
    }

    override fun openPronunciation(packId: Int) {
        activity.get()?.let { recentActivity ->
            val intent = Intent(recentActivity, PronunciationActivity::class.java).apply {
                putExtra("PACK_ID_EXTRA", packId)
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT)
            }
            recentActivity.startActivity(intent)
        }
    }

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT)
        }
        activity.get()?.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val intent = Intent(activity.get(), WinbackOfferActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT)
            putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        }
        activity.get()?.startActivity(intent)
    }
}
