package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class JourneySectionsResponse(
    @SerializedName("journey_sections")
    val journeySections: List<JourneySectionsItem>
)
