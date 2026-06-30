package com.lolaspeak.lolaspeak.networking.model.pronunciation

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class PronunciationProgressRequestData(
    @SerializedName("journey_unit")
    val journeyUnitId: Integer
)
