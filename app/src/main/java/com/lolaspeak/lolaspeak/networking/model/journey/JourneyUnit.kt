package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants

data class JourneyUnit(
    val completed: Boolean,
    val id: Int,
    val items: List<JourneyUnitItem>,
    val name: String
)
