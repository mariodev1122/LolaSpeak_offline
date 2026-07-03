package com.lolaspeak.lolaspeak.modules.wordspractice.networking

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest

interface WordsPracticeNetworkingInput {

    suspend fun generateAiGrammarSpeaking(i: Int): Any
    suspend fun getAiGrammarExercise(i: Int): Any
    suspend fun getGrammarTopicPracticeData(i: Int, i2: Int): Any
    suspend fun getJourneyWordsPracticeData(i: Int): Any
    suspend fun getWordsPracticeData(wordsPracticeRequest: WordsPracticeRequest): Any
    suspend fun postGrammarHistory(grammarHistoryRequest: GrammarHistoryRequest): Any
    suspend fun postGrammarTopicProgress(grammarTopicResultRequest: GrammarTopicResultRequest): Any
    suspend fun saveJourneyWordsState(i: Int, request: JourneyWordsProgressRequest): Any
    suspend fun saveWordsPracticeResult(wordsPracticeResultRequest: WordsPracticeResultRequest): Any
}
