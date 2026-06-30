package com.lolaspeak.lolaspeak.modules.giftactivation

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity
import com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor
import com.lolaspeak.lolaspeak.modules.giftactivation.networking.GiftActivationNetworking
import com.lolaspeak.lolaspeak.modules.giftactivation.presenter.GiftActivationPresenter
import com.lolaspeak.lolaspeak.modules.giftactivation.router.GiftActivationRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object GiftActivationConfigurator {
    fun configure(activity: GiftActivationActivity) {
        val giftActivationRouter = GiftActivationRouter(WeakReference(activity))
        val giftActivationPresenter = GiftActivationPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GiftActivationInteractor(
                giftActivationPresenter,
                GiftActivationNetworking(NetworkApi.INSTANCE.service),
                RemoteConfigService(),
                application.mixpanelAnalytics,
            ),
            giftActivationRouter,
        )
    }
}
