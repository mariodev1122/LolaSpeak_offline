package com.lolaspeak.lolaspeak.modules.wordstolearn.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant

interface WordsToLearnNetworkingInput {

    suspend fun getAiWordsToLearn(packId: Int): WordsToLearnDataResponse?
    suspend fun getDailyWordsWidgetData(): DailyWordsWidgetDataResponse?
    suspend fun getJourneyWordsToLearn(itemId: Int): WordsToLearnDataResponse?
    suspend fun getWordsToLearn(fromWidget: Boolean, state: NewOldTestVariant): WordsToLearnDataResponse?
    suspend fun saveJourneyWordsState(itemId: Int, request: JourneyWordsProgressRequest): OkResponse?
    suspend fun saveSelectedWords(words: List<WordSelectionAnswer>, batch: Boolean)
}
