package com.lolaspeak.lolaspeak.modules.pronunciation.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PhrasesPackSource
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

class PronunciationNetworking(
    private val apiService: NetworkApiService,
) : PronunciationNetworkingInput {

    override suspend fun getAiPronunciationList(i: Int): Any {
        return (try {
            apiService.getAiPronunciationList(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getPhrasesByEpisode(i: Int): Any {
        return (try {
            apiService.getPhrasesByEpisode(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getPhrasesByPack(i: Int): Any {
        return (try {
            apiService.getPhrasesByPack(i, PhrasesPackSource.SPEAK)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun savePhraseProgress(pronunciationProgressRequestData: PronunciationProgressRequestData): Any {
        return (try {
            apiService.savePhraseProgress(pronunciationProgressRequestData)
            Unit
        } catch (e: Exception) {
            Unit
        }) as Any
    }
}
