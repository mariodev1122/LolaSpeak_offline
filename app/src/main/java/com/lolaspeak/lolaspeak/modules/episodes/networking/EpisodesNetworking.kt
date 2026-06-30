package com.lolaspeak.lolaspeak.modules.episodes.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData

class EpisodesNetworking(
    private val apiService: NetworkApiService,
) : EpisodesNetworkingInput {

    override suspend fun getCourse(i: Int): CourseData? {
        return try {
            apiService.getCourse(i)
        } catch (e: Exception) {
            null
        }
    }

}
