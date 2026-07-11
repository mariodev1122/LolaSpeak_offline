package com.lolaspeak.lolaspeak.modules.practice.networking

import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

interface PracticeNetworkingInput {

    suspend fun getData(id: Int, unitId: Int): EpisodeData?
    suspend fun getData(id: Int): EpisodeData?
    suspend fun pushPhraseProgress(request: PronunciationProgressRequestData)
    suspend fun saveEpisodesProgress(request: EpisodeProgressRequest)
}
