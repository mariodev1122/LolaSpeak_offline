package com.lolaspeak.lolaspeak.modules.main.networking

import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.SubscriptionCancellationState
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse

interface MainNetworkingInput {

    suspend fun getShowWinbackOffer(): SubscriptionCancellationState?
    suspend fun healthCheck(): HealthCheckResponse?
    suspend fun prepareUnspeakable()
}
