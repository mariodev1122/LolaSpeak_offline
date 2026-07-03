package com.lolaspeak.lolaspeak.modules.words.networking

import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse

interface WordsNetworkingInput {

    suspend fun getWordsData(): WordsDataResponse?
    suspend fun getWordsUpdateData(): WordsUpdateDataResponse?
    suspend fun saveDailyWordsCount(i: Int): Boolean
    suspend fun sendUnspeakableItemFeedback(data: UnspeakableItemFeedbackRequestData)
}
