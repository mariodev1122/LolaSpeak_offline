package com.lolaspeak.lolaspeak.modules.journeysectionslist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService

class JourneySectionsListNetworking(
    private val apiService: NetworkApiService,
) : JourneySectionsListNetworkingInput {

    override suspend fun getJourneySections(): Any {
        return (try {
            apiService.getJourneysSections()
        } catch (e: Exception) {
            null
        }) as Any
    }
}
