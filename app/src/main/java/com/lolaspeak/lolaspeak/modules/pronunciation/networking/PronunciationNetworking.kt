package com.lolaspeak.lolaspeak.modules.pronunciation.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PhrasesPackSource
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

class PronunciationNetworking(
    private val apiService: NetworkApiService,
) : PronunciationNetworkingInput {

    override suspend fun getAiPronunciationList(i: Int): PronunciationPhrasesData? {
        return (try {
            apiService.getAiPronunciationList(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getPhrasesByEpisode(i: Int): PronunciationPhrasesData? {
        return (try {
            apiService.getPhrasesByEpisode(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getPhrasesByPack(i: Int): PronunciationPhrasesData? {
        return (try {
            apiService.getPhrasesByPack(i, PhrasesPackSource.SPEAK)
        } catch (e: Exception) {
            null
        })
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
