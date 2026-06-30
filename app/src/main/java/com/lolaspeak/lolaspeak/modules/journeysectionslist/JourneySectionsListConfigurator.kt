package com.lolaspeak.lolaspeak.modules.journeysectionslist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity
import com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor
import com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworking
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenter
import com.lolaspeak.lolaspeak.modules.journeysectionslist.router.JourneySectionsListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object JourneySectionsListConfigurator {
    fun configure(activity: JourneySectionsListActivity) {
        val journeySectionsListRouter = JourneySectionsListRouter(WeakReference(activity))
        val journeySectionsListPresenter = JourneySectionsListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            JourneySectionsListInteractor(
                journeySectionsListPresenter,
                JourneySectionsListNetworking(NetworkApi.INSTANCE.service),
                EnglishLevelNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
            ),
            journeySectionsListRouter,
        )
    }
}
