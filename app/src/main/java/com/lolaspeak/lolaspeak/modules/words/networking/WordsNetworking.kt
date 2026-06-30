package com.lolaspeak.lolaspeak.modules.words.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.main.DailyWordsCountRequest

class WordsNetworking(
    private val apiService: NetworkApiService,
) : WordsNetworkingInput {

    override suspend fun getWordsData(): Any {
        return (try {
            apiService.getWordsData()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getWordsUpdateData(): Any {
        return (try {
            apiService.getWordsUpdateData()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveDailyWordsCount(i: Int): Any {
        return try {
            apiService.saveDailyWordsCount(DailyWordsCountRequest(i))
            true
        } catch (_: Exception) {
            false
        } as Any
    }

    override suspend fun sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData: UnspeakableItemFeedbackRequestData): Any {
        return (try {
            apiService.sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData)
            Unit
        } catch (e: Exception) {
            Unit
        }) as Any
    }
}
