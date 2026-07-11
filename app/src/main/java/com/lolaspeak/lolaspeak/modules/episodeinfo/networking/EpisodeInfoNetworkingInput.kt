package com.lolaspeak.lolaspeak.modules.episodeinfo.networking

import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo

interface EpisodeInfoNetworkingInput {

    suspend fun checkCourseIsCompleted(courseId: Int): CourseCompletedInfo?
    suspend fun getEpisodeInfo(episodeId: Int): EpisodeInfoData?
}
