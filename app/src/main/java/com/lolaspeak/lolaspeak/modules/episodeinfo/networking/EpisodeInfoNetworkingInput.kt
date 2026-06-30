package com.lolaspeak.lolaspeak.modules.episodeinfo.networking

import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo
import kotlin.coroutines.Continuation

interface EpisodeInfoNetworkingInput {

    suspend fun checkCourseIsCompleted(i: Int): CourseCompletedInfo?
    suspend fun getEpisodeInfo(i: Int): EpisodeInfoData?
}
