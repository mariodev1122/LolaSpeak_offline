package com.lolaspeak.lolaspeak.modules.tips.networking

import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData
import kotlin.Unit
import kotlin.coroutines.Continuation

interface TipsNetworkingInput {

    suspend fun getEpisodeTips(episodeId: Int): TipsData?
    suspend fun getEpisodeTipsFromJourney(episodeId: Int, unitId: Int): TipsData?
    suspend fun getTip(tipId: Int): TipsData?
    suspend fun getWatchVideo(videoId: Int): TipsData?
    suspend fun saveTipProgress(tipsProgressRequestData: TipsProgressRequestData)
    suspend fun saveWatchProgress(watchVideoProgressRequestData: WatchVideoProgressRequestData)
}
