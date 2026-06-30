package com.lolaspeak.lolaspeak.modules.episodes

import android.app.Activity
import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor
import com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworking
import com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenter
import com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object EpisodesConfigurator {
    fun configure(activity: EpisodesActivity) {
        val episodesRouter = EpisodesRouter(WeakReference(activity))
        val episodesPresenter = EpisodesPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            EpisodesInteractor(
                EpisodesNetworking(NetworkApi.INSTANCE.service),
                episodesPresenter,
                application.mixpanelAnalytics,
                application.localStorage,
                PaywallService(NetworkApi.INSTANCE.service),
                getCourseId(activity),
            ),
            episodesRouter,
        )
    }

    private fun getCourseId(activity: Activity): Int {
        return activity.intent.getIntExtra(EpisodesActivity.COURSE_ID_EXTRA, -1)
    }
}
