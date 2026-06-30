package com.lolaspeak.lolaspeak.modules.grammarspeaking.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse

class GrammarSpeakingNetworking(
    private val apiService: NetworkApiService,
) : GrammarSpeakingNetworkingInput {

    override suspend fun deleteGrammarSpeaking(i: Int): Any {
        return (try {
            apiService.deleteGrammarSpeaking(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getGrammarSpeaking(i: Int, i2: Int): Any {
        return (try {
            apiService.getGrammarSpeaking(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getGrammarSpeaking(i: Int): Any {
        return (try {
            apiService.getGrammarSpeaking(i)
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

    override suspend fun postGrammarSpeakingProgress(i: Int, grammarSpeakingProgressRequest: GrammarSpeakingProgressRequest): Any {
        return (try {
            apiService.postGrammarSpeakingProgress(i, grammarSpeakingProgressRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun putGrammarSpeakingCompare(i: Int, grammarSpeakingCompareRequest: GrammarSpeakingCompareRequest): Any {
        return (try {
            apiService.putGrammarSpeakingCompare(i, grammarSpeakingCompareRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
