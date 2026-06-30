package com.lolaspeak.lolaspeak.modules.universalfeedback.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData

class UniversalFeedbackNetworking(
    private val apiService: NetworkApiService,
) : UniversalFeedbackNetworkingInput {

    override suspend fun sendFeedback(universalFeedbackRequestData: UniversalFeedbackRequestData): Any {
        return (try {
            apiService.sendUniversalFeedback(universalFeedbackRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
