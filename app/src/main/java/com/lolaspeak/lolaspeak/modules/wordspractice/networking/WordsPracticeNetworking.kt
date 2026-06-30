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

    override suspend fun generateAiGrammarSpeaking(i: Int): Any {
        return (try {
            apiService.generateAiGrammarSpeaking(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getAiGrammarExercise(i: Int): Any {
        return (try {
            apiService.getAiGrammarExercise(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getGrammarTopicPracticeData(i: Int, i2: Int): Any {
        return (try {
            apiService.getGrammarTopic(i, i2)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getJourneyWordsPracticeData(i: Int): Any {
        return (try {
            apiService.getJourneyWordsPracticeData(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getWordsPracticeData(wordsPracticeRequest: WordsPracticeRequest): Any {
        return (try {
            apiService.startWordsPractice(wordsPracticeRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun postGrammarHistory(grammarHistoryRequest: GrammarHistoryRequest): Any {
        return (try {
            apiService.postGrammarHistory(grammarHistoryRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun postGrammarTopicProgress(grammarTopicResultRequest: GrammarTopicResultRequest): Any {
        return (try {
            apiService.postGrammarTopicProgress(grammarTopicResultRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveJourneyWordsState(i: Int, journeyWordsProgressRequest: JourneyWordsProgressRequest): Any {
        return (try {
            apiService.saveJourneyWordsState(i, journeyWordsProgressRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveWordsPracticeResult(wordsPracticeResultRequest: WordsPracticeResultRequest): Any {
        return (try {
            apiService.saveWordsPracticeResult(wordsPracticeResultRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
