package com.lolaspeak.lolaspeak.modules.familyplanadd.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest

class FamilyPlanAddNetworking(
    private val apiService: NetworkApiService,
) : FamilyPlanAddNetworkingInput {

    override suspend fun addFamilyPlanAccount(familyPlanAccountRequest: FamilyPlanAccountRequest): OkResponse? {
        return (try {
            apiService.addFamilyPlanAccount(familyPlanAccountRequest)
        } catch (e: Exception) {
            null
        })
    }

}
