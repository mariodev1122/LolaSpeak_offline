package com.lolaspeak.lolaspeak.modules.grammartheory.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse

class GrammarTheoryNetworking(
    private val apiService: NetworkApiService,
) : GrammarTheoryNetworkingInput {

    override suspend fun getGrammarTheoryByAiContentId(i: Int): GrammarTheoryResponse? {
        return (try {
            apiService.getGrammarTheoryByAiContentId(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarTheoryById(i: Int): GrammarTheoryResponse? {
        return (try {
            apiService.getGrammarTheoryById(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarTheoryByIdAndProgramId(i: Int, i2: Int): GrammarTheoryResponse? {
        return (try {
            apiService.getGrammarTheoryByIdAndProgramId(i, i2)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun postGrammarHistory(grammarHistoryRequest: GrammarHistoryRequest): OkResponse? {
        return (try {
            apiService.postGrammarHistory(grammarHistoryRequest)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun postGrammarTheoryProgress(i: Int): OkResponse? {
        return (try {
            apiService.postGrammarTheoryProgress(i)
        } catch (e: Exception) {
            null
        })
    }

}
