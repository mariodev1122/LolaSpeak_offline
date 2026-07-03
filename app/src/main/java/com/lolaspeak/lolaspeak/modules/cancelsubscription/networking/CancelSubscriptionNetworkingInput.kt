package com.lolaspeak.lolaspeak.modules.cancelsubscription.networking

import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData

interface CancelSubscriptionNetworkingInput {

    suspend fun sendSubscriptionCancellationFeedback(data: CancelSubscriptionFeedbackData)
}
