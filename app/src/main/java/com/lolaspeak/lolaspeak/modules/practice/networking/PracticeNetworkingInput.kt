package com.lolaspeak.lolaspeak.modules.practice.networking

import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

interface PracticeNetworkingInput {

    suspend fun getData(i: Int, i2: Int): EpisodeData?
    suspend fun getData(i: Int): EpisodeData?
    suspend fun pushPhraseProgress(request: PronunciationProgressRequestData)
    suspend fun saveEpisodesProgress(request: EpisodeProgressRequest)
}
