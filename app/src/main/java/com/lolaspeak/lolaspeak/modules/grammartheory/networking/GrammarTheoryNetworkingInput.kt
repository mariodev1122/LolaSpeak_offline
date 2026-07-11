package com.lolaspeak.lolaspeak.modules.grammartheory.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse

interface GrammarTheoryNetworkingInput {

    suspend fun getGrammarTheoryByAiContentId(id: Int): GrammarTheoryResponse?
    suspend fun getGrammarTheoryById(id: Int): GrammarTheoryResponse?
    suspend fun getGrammarTheoryByIdAndProgramId(id: Int, programId: Int): GrammarTheoryResponse?
    suspend fun postGrammarHistory(grammarHistoryRequest: GrammarHistoryRequest): OkResponse?
    suspend fun postGrammarTheoryProgress(id: Int): OkResponse?
}
