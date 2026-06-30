package com.lolaspeak.lolaspeak.modules.review.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService

class ReviewNetworking(
    private val apiService: NetworkApiService,
) : ReviewNetworkingInput {

    override suspend fun getEpisodeData(episodeId: Int): Any {
        return (try {
            apiService.getEpisode(episodeId)
        } catch (e: Exception) {
            null
        }) as Any
    }
}
