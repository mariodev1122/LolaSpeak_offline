package com.lolaspeak.lolaspeak.networking.model.journey

import com.google.gson.annotations.SerializedName

data class JourneyItemProgressRequest(
    @SerializedName("item_id")
    val itemId: Int,
    @SerializedName("include_tips")
    val includeTips: Boolean
)
