package com.lolaspeak.lolaspeak.modules.settings.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest

class SettingsNetworking(
    private val apiService: NetworkApiService,
) : SettingsNetworkingInput {

    override suspend fun deleteAccount(): Any {
        try {
            apiService.deleteAccount()
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveNotifications(z: Boolean, str: String): Any {
        try {
            apiService.saveNotifications(NotificationRequest(z, str))
        } catch (_: Exception) {
        }
        return Unit as Any
    }
}
