package com.lolaspeak.lolaspeak.modules.faqlist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService

class FaqListNetworking(
    private val apiService: NetworkApiService,
) : FaqListNetworkingInput {

    override suspend fun getFaq(): Any {
        return (try {
            apiService.getFaq()
        } catch (e: Exception) {
            null
        }) as Any
    }
}
