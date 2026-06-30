package com.lolaspeak.lolaspeak.modules.giftactivation.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService

class GiftActivationNetworking(
    private val apiService: NetworkApiService,
) : GiftActivationNetworkingInput {

    override suspend fun activateGiftCode(code: String) =
        try {
            apiService.activateGiftCode(code)
        } catch (e: Exception) {
            null
        }
}
