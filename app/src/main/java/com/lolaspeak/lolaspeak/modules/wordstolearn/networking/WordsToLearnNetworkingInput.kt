package com.lolaspeak.lolaspeak.modules.wordstolearn.networking

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant

interface WordsToLearnNetworkingInput {

    suspend fun getAiWordsToLearn(i: Int): Any
    suspend fun getDailyWordsWidgetData(): DailyWordsWidgetDataResponse?
    suspend fun getJourneyWordsToLearn(i: Int): Any
    suspend fun getWordsToLearn(z: Boolean, newOldTestVariant: NewOldTestVariant): Any
    suspend fun saveJourneyWordsState(i: Int, request: JourneyWordsProgressRequest): Any
    suspend fun saveSelectedWords(list: List<WordSelectionAnswer>, z: Boolean): Any
}
