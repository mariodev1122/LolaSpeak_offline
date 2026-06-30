package com.lolaspeak.lolaspeak.modules.wordsreward.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse

class WordsRewardNetworking(
    private val apiService: NetworkApiService,
) : WordsRewardNetworkingInput {

    override suspend fun retrieveWordsPracticeStatistics(wordsPracticeStatisticsRequest: WordsPracticeStatisticsRequest): Any {
        return (try {
            apiService.retrieveWordsPracticeStatistics(wordsPracticeStatisticsRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
