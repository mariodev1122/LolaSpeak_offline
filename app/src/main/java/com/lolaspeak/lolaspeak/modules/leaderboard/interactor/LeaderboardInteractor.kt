package com.lolaspeak.lolaspeak.modules.leaderboard.interactor

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboard.presenter.LeaderboardPresenterInput
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LeaderboardInteractor(
    private val presenter: LeaderboardPresenterInput,
    private val networking: LeaderboardNetworkingInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
) : LeaderboardInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null

    override fun initialize() {
        initializationJob?.cancel()
        launch(Dispatchers.Main) {
            presenter.presentLoaderState(true)
        }
        initializationJob = launch(Dispatchers.IO) {
            val response = networking.getLeaderboard() as? LeaderboardResponse ?: return@launch
            val endTimestamp = response.endTimestamp
            val leagues = response.data.leagues.map { league ->
                LeaderboardLeagueItem(
                    current = league.current,
                    image = league.image.orEmpty(),
                    name = league.name.orEmpty(),
                )
            }
            val users = response.data.users.map { user -> LeaderboardUserItem(user) }
            withContext(Dispatchers.Main) {
                presenter.presentLeaderboard(endTimestamp, leagues, users)
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun requestClose() {
        mixpanelAnalytics.LEADERBOARD_TABLE_CLOSE()
        presenter.close()
    }
}
