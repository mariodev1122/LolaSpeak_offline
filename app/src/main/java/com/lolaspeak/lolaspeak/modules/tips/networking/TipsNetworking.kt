package com.lolaspeak.lolaspeak.modules.tips.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData

class TipsNetworking(
    private val apiService: NetworkApiService,
) : TipsNetworkingInput {

    override suspend fun getEpisodeTips(episodeId: Int): Any {
        return (try {
            apiService.getEpisodeTips(episodeId)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getEpisodeTipsFromJourney(episodeId: Int, unitId: Int): Any {
        return (try {
            apiService.getEpisodeTipsFromJourney(episodeId, unitId)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getTip(tipId: Int): Any {
        return (try {
            apiService.getTip(tipId)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getWatchVideo(videoId: Int): Any {
        return (try {
            apiService.getWatchVideo(videoId)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveTipProgress(tipsProgressRequestData: TipsProgressRequestData): Any {
        return (try {
            apiService.saveTipProgress(tipsProgressRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveWatchProgress(watchVideoProgressRequestData: WatchVideoProgressRequestData): Any {
        return (try {
            apiService.saveWatchVideoProgress(watchVideoProgressRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }
}
