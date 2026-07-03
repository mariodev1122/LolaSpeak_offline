package com.lolaspeak.lolaspeak.modules.pronunciation.networking

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import kotlin.Unit
import kotlin.coroutines.Continuation

interface PronunciationNetworkingInput {

    suspend fun getAiPronunciationList(i: Int): PronunciationPhrasesData?
    suspend fun getPhrasesByEpisode(i: Int): PronunciationPhrasesData?
    suspend fun getPhrasesByPack(i: Int): PronunciationPhrasesData?
    suspend fun savePhraseProgress(pronunciationProgressRequestData: PronunciationProgressRequestData): Any
}
