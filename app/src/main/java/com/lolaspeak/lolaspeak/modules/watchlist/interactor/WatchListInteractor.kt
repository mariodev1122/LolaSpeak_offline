package com.lolaspeak.lolaspeak.modules.watchlist.interactor

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.modules.watchlist.networking.WatchListNetworkingInput
import com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WatchListInteractor(
    private val presenter: WatchListPresenterInput,
    private val watchListNetworking: WatchListNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val watchPackId: Int,
) : WatchListInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            withContext(Dispatchers.Main) {
                presenter.presentLoaderState(true)
            }
            val watchPackData = watchListNetworking.getWatchPack(watchPackId) as? WatchPackData
            if (watchPackData == null) {
                withContext(Dispatchers.Main) {
                    close()
                }
                return@launch
            }
            val watchPackItem = WatchPackItem(watchPackData)
            withContext(Dispatchers.Main) {
                presenter.presentVideoList(watchPackItem)
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun onResume() {
        initialize()
        checkXpChange()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    override fun requestTipsActivity(watchPackItemVideo: WatchPackItemVideo) {
        if (watchPackItemVideo.isAvailable) {
            presenter.presentTipsActivity(watchPackItemVideo.tipId)
            return
        }
        if (watchPackItemVideo.type == WatchPackItemType.GIFTS) {
            presenter.presentLockedGiftContentHint()
            return
        }
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            presenter.presentWinbackOffer()
        } else {
            presenter.presentPaywall()
        }
    }
}
