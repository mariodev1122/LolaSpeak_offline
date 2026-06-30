package com.lolaspeak.lolaspeak.modules.phrasepacklist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService

class PhrasePackListNetworking(
    private val apiService: NetworkApiService,
) : PhrasePackListNetworkingInput {

    override suspend fun getPhrasePacks(): Any {
        return (try {
            apiService.getPhrasePacks()
        } catch (e: Exception) {
            null
        }) as Any
    }
}
