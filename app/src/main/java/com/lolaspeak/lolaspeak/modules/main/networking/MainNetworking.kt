package com.lolaspeak.lolaspeak.modules.main.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import java.time.ZonedDateTime

class MainNetworking(
    private val apiService: NetworkApiService,
) : MainNetworkingInput {

    override suspend fun getShowWinbackOffer(): Any {
        return (try {
            apiService.getSubscriptionCancellationState()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun healthCheck(): HealthCheckResponse? {
        return (try {
            apiService.healthCheck(ZonedDateTime.now().offset.totalSeconds)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun prepareUnspeakable(): Any {
        return (try {
            apiService.prepareUnspeakable()
            Unit
        } catch (e: Exception) {
            Unit
        }) as Any
    }
}
