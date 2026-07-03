package com.lolaspeak.lolaspeak.modules.grammarspeaking.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse

interface GrammarSpeakingNetworkingInput {

    suspend fun deleteGrammarSpeaking(i: Int): OkResponse?
    suspend fun getGrammarSpeaking(i: Int, i2: Int): GrammarSpeakingResponse?
    suspend fun getGrammarSpeaking(i: Int): GrammarSpeakingResponse?
    suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse?
    suspend fun postGrammarSpeakingProgress(i: Int, request: GrammarSpeakingProgressRequest): GrammarSpeakingProgressResponse?
    suspend fun putGrammarSpeakingCompare(i: Int, request: GrammarSpeakingCompareRequest): GrammarSpeakingCompareResponse?
}
