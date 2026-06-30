package com.lolaspeak.lolaspeak.modules.grammartheory.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse

class GrammarTheoryNetworking(
    private val apiService: NetworkApiService,
) : GrammarTheoryNetworkingInput {

    override suspend fun getGrammarTheoryByAiContentId(i: Int): Any {
        return (try {
            apiService.getGrammarTheoryByAiContentId(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getGrammarTheoryById(i: Int): Any {
        return (try {
            apiService.getGrammarTheoryById(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getGrammarTheoryByIdAndProgramId(i: Int, i2: Int): Any {
        return (try {
            apiService.getGrammarTheoryByIdAndProgramId(i, i2)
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

    override suspend fun postGrammarTheoryProgress(i: Int): Any {
        return (try {
            apiService.postGrammarTheoryProgress(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
