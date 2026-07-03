package com.lolaspeak.lolaspeak.modules.main.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.SubscriptionCancellationState
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import java.time.ZonedDateTime

class MainNetworking(
    private val apiService: NetworkApiService,
) : MainNetworkingInput {

    override suspend fun getShowWinbackOffer(): SubscriptionCancellationState? {
        return (try {
            apiService.getSubscriptionCancellationState()
        } catch (_: Exception) {
            null
        })
    }

    override suspend fun healthCheck(): HealthCheckResponse? {
        return (try {
            apiService.healthCheck(ZonedDateTime.now().offset.totalSeconds)
        } catch (_: Exception) {
            null
        })
    }

    override suspend fun prepareUnspeakable() {
        (try {
            apiService.prepareUnspeakable()
        } catch (_: Exception) {
        })
    }
}
