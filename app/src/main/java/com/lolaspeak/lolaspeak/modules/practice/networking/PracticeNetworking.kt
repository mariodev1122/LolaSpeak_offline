package com.lolaspeak.lolaspeak.modules.practice.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

class PracticeNetworking(
    private val apiService: NetworkApiService,
) : PracticeNetworkingInput {

    override suspend fun getData(i: Int, i2: Int): Any {
        return (try {
            apiService.getEpisodeFromJourney(i, i2)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getData(i: Int): Any {
        return (try {
            apiService.getEpisode(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun pushPhraseProgress(pronunciationProgressRequestData: PronunciationProgressRequestData): Any {
        return (try {
            apiService.savePhraseProgress(pronunciationProgressRequestData)
            Unit
        } catch (e: Exception) {
            Unit
        }) as Any
    }

    override suspend fun saveEpisodesProgress(episodeProgressRequest: EpisodeProgressRequest): Any {
        return (try {
            apiService.saveEpisodesProgress(episodeProgressRequest)
            Unit
        } catch (e: Exception) {
            Unit
        }) as Any
    }
}
