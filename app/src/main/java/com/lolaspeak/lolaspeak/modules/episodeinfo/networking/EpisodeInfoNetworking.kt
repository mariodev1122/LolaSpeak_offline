package com.lolaspeak.lolaspeak.modules.episodeinfo.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo

class EpisodeInfoNetworking(
    private val apiService: NetworkApiService,
) : EpisodeInfoNetworkingInput {

    override suspend fun checkCourseIsCompleted(i: Int): CourseCompletedInfo? {
        return try {
            apiService.checkCourseIsCompleted(i)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getEpisodeInfo(i: Int): EpisodeInfoData? {
        return try {
            apiService.getEpisodeInfo(i)
        } catch (e: Exception) {
            null
        }
    }

}
