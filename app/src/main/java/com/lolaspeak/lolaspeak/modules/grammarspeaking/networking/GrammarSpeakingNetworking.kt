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

    override suspend fun deleteGrammarSpeaking(i: Int): OkResponse? {
        return (try {
            apiService.deleteGrammarSpeaking(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarSpeaking(i: Int, i2: Int): GrammarSpeakingResponse? {
        return (try {
            apiService.getGrammarSpeaking(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarSpeaking(i: Int): GrammarSpeakingResponse? {
        return (try {
            apiService.getGrammarSpeaking(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse? {
        return (try {
            apiService.postGrammarHistory(request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun postGrammarSpeakingProgress(i: Int, request: GrammarSpeakingProgressRequest): GrammarSpeakingProgressResponse? {
        return (try {
            apiService.postGrammarSpeakingProgress(i, request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun putGrammarSpeakingCompare(i: Int, request: GrammarSpeakingCompareRequest): GrammarSpeakingCompareResponse? {
        return (try {
            apiService.putGrammarSpeakingCompare(i, request)
        } catch (e: Exception) {
            null
        })
    }

}
