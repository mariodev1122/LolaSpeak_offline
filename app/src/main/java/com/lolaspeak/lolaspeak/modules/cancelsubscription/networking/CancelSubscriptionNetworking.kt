package com.lolaspeak.lolaspeak.modules.cancelsubscription.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData

class CancelSubscriptionNetworking(
    private val apiService: NetworkApiService,
) : CancelSubscriptionNetworkingInput {

    override suspend fun sendSubscriptionCancellationFeedback(cancelSubscriptionFeedbackData: CancelSubscriptionFeedbackData): Any {
        return (try {
            apiService.sendSubscriptionCancellationFeedback(cancelSubscriptionFeedbackData)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
