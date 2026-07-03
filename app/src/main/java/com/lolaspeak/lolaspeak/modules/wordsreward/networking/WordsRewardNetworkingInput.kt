package com.lolaspeak.lolaspeak.modules.wordsreward.networking

import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse

interface WordsRewardNetworkingInput {

    suspend fun retrieveWordsPracticeStatistics(request: WordsPracticeStatisticsRequest): WordsPracticeStatisticsResponse?
}
