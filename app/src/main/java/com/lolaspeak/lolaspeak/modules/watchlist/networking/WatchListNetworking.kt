package com.lolaspeak.lolaspeak.modules.watchlist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData

class WatchListNetworking(
    private val apiService: NetworkApiService,
) : WatchListNetworkingInput {

    override suspend fun getWatchPack(i: Int): WatchPackData? {
        return (try {
            apiService.getWatchPackById(i)
        } catch (e: Exception) {
            null
        })
    }

}
