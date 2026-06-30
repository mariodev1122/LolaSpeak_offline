package com.lolaspeak.lolaspeak.modules.winbackoffer.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData

class WinbackOfferNetworking(
    private val apiService: NetworkApiService,
) : WinbackOfferNetworkingInput {

    override suspend fun sendSubscriptionCancellationFeedback(cancelSubscriptionFeedbackData: CancelSubscriptionFeedbackData): Any {
        return (try {
            apiService.sendSubscriptionCancellationFeedback(cancelSubscriptionFeedbackData)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
