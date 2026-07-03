package com.lolaspeak.lolaspeak.modules.wordspractice.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest

class WordsPracticeNetworking(
    private val apiService: NetworkApiService,
) : WordsPracticeNetworkingInput {

    override suspend fun generateAiGrammarSpeaking(i: Int): AiGenerateGrammarSpeakingResponse? {
        return (try {
            apiService.generateAiGrammarSpeaking(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getAiGrammarExercise(i: Int): WordsPracticeDataResponse? {
        return (try {
            apiService.getAiGrammarExercise(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarTopicPracticeData(i: Int, i2: Int): WordsPracticeDataResponse? {
        return (try {
            apiService.getGrammarTopic(i, i2)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getJourneyWordsPracticeData(i: Int): WordsPracticeDataResponse? {
        return (try {
            apiService.getJourneyWordsPracticeData(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getWordsPracticeData(request: WordsPracticeRequest): WordsPracticeDataResponse? {
        return try {
            apiService.startWordsPractice(request)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse? {
        return (try {
            apiService.postGrammarHistory(request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun postGrammarTopicProgress(request: GrammarTopicResultRequest) {
        try {
            apiService.postGrammarTopicProgress(request)
        } catch (e: Exception) {
        }
    }

    override suspend fun saveJourneyWordsState(i: Int, request: JourneyWordsProgressRequest): OkResponse? {
        return (try {
            apiService.saveJourneyWordsState(i, request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveWordsPracticeResult(request: WordsPracticeResultRequest) {
        try {
            apiService.saveWordsPracticeResult(request)
        } catch (e: Exception) {
        }
    }

}
