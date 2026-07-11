package com.lolaspeak.lolaspeak.modules.practice.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

class PracticeNetworking(
    private val apiService: NetworkApiService,
) : PracticeNetworkingInput {

    override suspend fun getData(id: Int, unitId: Int): EpisodeData? {
        return (try {
            apiService.getEpisodeFromJourney(id, unitId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getData(id: Int): EpisodeData? {
        return (try {
            apiService.getEpisode(id)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun pushPhraseProgress(request: PronunciationProgressRequestData) {
        try {
            apiService.savePhraseProgress(request)
        } catch (e: Exception) {
        }
    }

    override suspend fun saveEpisodesProgress(request: EpisodeProgressRequest) {
        try {
            apiService.saveEpisodesProgress(request)
        } catch (e: Exception) {
        }
    }
}
