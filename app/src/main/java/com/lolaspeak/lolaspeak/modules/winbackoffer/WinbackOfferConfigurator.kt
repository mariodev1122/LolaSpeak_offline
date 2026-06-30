package com.lolaspeak.lolaspeak.modules.winbackoffer

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor
import com.lolaspeak.lolaspeak.modules.winbackoffer.networking.WinbackOfferNetworking
import com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenter
import com.lolaspeak.lolaspeak.modules.winbackoffer.router.WinbackOfferRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object WinbackOfferConfigurator {
    fun configure(activity: WinbackOfferActivity) {
        val application = activity.application as Application
        val winbackOfferRouter = WinbackOfferRouter(WeakReference(activity))
        val winbackOfferPresenter = WinbackOfferPresenter(WeakReference(activity))
        val remoteConfigService = RemoteConfigService()
        activity.configure(
            WinbackOfferInteractor(
                winbackOfferPresenter,
                WinbackOfferNetworking(NetworkApi.INSTANCE.service),
                PaywallService(NetworkApi.INSTANCE.service),
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
                application.mixpanelAnalytics,
                application.localStorage,
                remoteConfigService,
                getActivitySource(activity),
                getEpisodeName(activity),
                getIsFirstOffer(activity),
            ),
            winbackOfferRouter,
        )
    }

    private fun getActivitySource(activity: WinbackOfferActivity): Source {
        return activity.intent.getSerializableExtra("ACTIVITY_SOURCE_EXTRA") as Source
    }

    private fun getEpisodeName(activity: WinbackOfferActivity): String {
        return activity.intent.getStringExtra("EPISODE_NAME_EXTRA") ?: ""
    }

    private fun getIsFirstOffer(activity: WinbackOfferActivity): Boolean {
        return activity.intent.getBooleanExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
    }
}
