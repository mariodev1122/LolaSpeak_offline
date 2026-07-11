package com.lolaspeak.lolaspeak.modules.episodes.networking

import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData

interface EpisodesNetworkingInput {

    suspend fun getCourse(id: Int): CourseData?
}
