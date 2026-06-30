package com.lolaspeak.lolaspeak.modules.journeysettings.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest

class JourneySettingsNetworking(
    private val apiService: NetworkApiService,
) : JourneySettingsNetworkingInput {

    override suspend fun getJourneyItemTypes(): Any {
        return (try {
            apiService.getJourneyItemTypes()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveJourneyItemTypes(journeySaveItemTypesRequest: JourneySaveItemTypesRequest): Any {
        return (try {
            apiService.saveJourneyItemTypes(journeySaveItemTypesRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
