package com.lolaspeak.lolaspeak.modules.journeysettings

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity
import com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor
import com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworking
import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenter
import com.lolaspeak.lolaspeak.modules.journeysettings.router.JourneySettingsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

object JourneySettingsConfigurator {
    fun configure(activity: JourneySettingsActivity) {
        val journeySettingsRouter = JourneySettingsRouter(WeakReference(activity))
        val journeySettingsPresenter = JourneySettingsPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            JourneySettingsInteractor(
                journeySettingsPresenter,
                JourneySettingsNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                getSource(activity),
            ),
            journeySettingsRouter,
        )
    }

    private fun getSource(activity: JourneySettingsActivity): Source =
        activity.intent.getSerializableExtra("ACTIVITY_SOURCE_EXTRA") as Source
}
