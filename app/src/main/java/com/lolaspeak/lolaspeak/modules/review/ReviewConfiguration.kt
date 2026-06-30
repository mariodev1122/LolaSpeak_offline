package com.lolaspeak.lolaspeak.modules.review

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity
import com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor
import com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworking
import com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenter
import com.lolaspeak.lolaspeak.modules.review.router.ReviewRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.downloader.DownloaderService
import java.lang.ref.WeakReference

object ReviewConfiguration {
    fun configure(activity: ReviewActivity) {
        val reviewRouter = ReviewRouter(WeakReference(activity))
        val reviewPresenter = ReviewPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            ReviewInteractor(
                reviewPresenter,
                ReviewNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                application.localStorage,
                getEpisode(activity),
                getSource(activity),
                getEpisodeMode(activity),
                DownloaderService(activity.cacheDir),
            ),
            reviewRouter,
        )
    }

    private fun getEpisode(activity: ReviewActivity): EpisodeInfoData? {
        return activity.intent.getParcelableExtra(ReviewActivity.EPISODE_EXTRA)
    }

    private fun getSource(activity: ReviewActivity): Source {
        return activity.intent.getSerializableExtra("ACTIVITY_SOURCE_EXTRA") as Source
    }

    private fun getEpisodeMode(activity: ReviewActivity): EpisodeMode {
        return activity.intent.getSerializableExtra(ReviewActivity.EPISODE_MODE_EXTRA) as EpisodeMode
    }
}
