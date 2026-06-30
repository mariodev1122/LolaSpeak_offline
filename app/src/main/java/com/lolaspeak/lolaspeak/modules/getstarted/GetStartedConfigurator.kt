package com.lolaspeak.lolaspeak.modules.getstarted

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity
import com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractor
import com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenter
import com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object GetStartedConfigurator {
    fun configure(activity: GetStartedActivity) {
        val getStartedRouter = GetStartedRouter(WeakReference(activity))
        val getStartedPresenter = GetStartedPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GetStartedInteractor(
                getStartedPresenter,
                RemoteConfigService(),
                PaywallService(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
            ),
            getStartedRouter,
        )
    }
}
