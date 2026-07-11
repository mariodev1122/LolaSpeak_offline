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

    override suspend fun generateAiGrammarSpeaking(id: Int): AiGenerateGrammarSpeakingResponse? {
        return (try {
            apiService.generateAiGrammarSpeaking(id)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getAiGrammarExercise(id: Int): WordsPracticeDataResponse? {
        return (try {
            apiService.getAiGrammarExercise(id)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarTopicPracticeData(id: Int, programid: Int): WordsPracticeDataResponse? {
        return (try {
            apiService.getGrammarTopic(id, programid)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getJourneyWordsPracticeData(itemId: Int): WordsPracticeDataResponse? {
        return (try {
            apiService.getJourneyWordsPracticeData(itemId)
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

    override suspend fun saveJourneyWordsState(itemId: Int, request: JourneyWordsProgressRequest): OkResponse? {
        return (try {
            apiService.saveJourneyWordsState(itemId, request)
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
