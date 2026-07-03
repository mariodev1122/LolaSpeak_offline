package com.lolaspeak.lolaspeak.modules.giftpurchase.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse

class GiftPurchaseNetworking(
    private val apiService: NetworkApiService,
) : GiftPurchaseNetworkingInput {

    override suspend fun generateGiftCode(str: String, giftCodeGenerationParams: GiftCodeGenerationParams): GiftCodeGenerationResponse? {
        return (try {
            apiService.generateGiftCode(str, giftCodeGenerationParams)
        } catch (e: Exception) {
            null
        })
    }

}
