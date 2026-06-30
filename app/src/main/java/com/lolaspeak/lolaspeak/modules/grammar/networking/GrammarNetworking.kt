package com.lolaspeak.lolaspeak.modules.grammar.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse

class GrammarNetworking(
    private val apiService: NetworkApiService,
) : GrammarNetworkingInput {

    override suspend fun getGrammarProgram(): Any {
        return (try {
            apiService.getGrammarProgram()
        } catch (e: Exception) {
            null
        }) as Any
    }

}
