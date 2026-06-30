package com.lolaspeak.lolaspeak.modules.familyplanlist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse

class FamilyPlanListNetworking(
    private val apiService: NetworkApiService,
) : FamilyPlanListNetworkingInput {

    override suspend fun deleteFamilyPlanAccount(i: Int): Any {
        return (try {
            apiService.deleteFamilyPlanAccount(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getFamilyplanData(): Any {
        return (try {
            apiService.getFamilyplanData()
        } catch (e: Exception) {
            null
        }) as Any
    }

}
