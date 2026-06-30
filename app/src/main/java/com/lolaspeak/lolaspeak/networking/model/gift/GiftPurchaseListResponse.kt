package com.lolaspeak.lolaspeak.networking.model.gift

import com.facebook.appevents.iap.InAppPurchaseConstants

data class GiftPurchaseListResponse(
    val purchases: List<GiftPurchase>
)
