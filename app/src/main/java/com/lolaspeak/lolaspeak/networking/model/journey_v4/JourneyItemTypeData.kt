package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.google.gson.annotations.SerializedName

data class JourneyItemTypeData(
    @SerializedName("item_type")
    val itemType: String,
    val disabled: Boolean
)
