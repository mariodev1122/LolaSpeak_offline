package com.lolaspeak.lolaspeak.modules.tips.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData

class TipsNetworking(
    private val apiService: NetworkApiService,
) : TipsNetworkingInput {

    override suspend fun getEpisodeTips(episodeId: Int): TipsData? {
        return (try {
            apiService.getEpisodeTips(episodeId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getEpisodeTipsFromJourney(episodeId: Int, unitId: Int): TipsData? {
        return (try {
            apiService.getEpisodeTipsFromJourney(episodeId, unitId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getTip(tipId: Int): TipsData? {
        return (try {
            apiService.getTip(tipId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getWatchVideo(videoId: Int): TipsData? {
        return (try {
            apiService.getWatchVideo(videoId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveTipProgress(tipsProgressRequestData: TipsProgressRequestData) {
        try {
            apiService.saveTipProgress(tipsProgressRequestData)
        } catch (e: Exception) {
        }
    }

    override suspend fun saveWatchProgress(watchVideoProgressRequestData: WatchVideoProgressRequestData) {
        try {
            apiService.saveWatchVideoProgress(watchVideoProgressRequestData)
        } catch (e: Exception) {
        }
    }
}
