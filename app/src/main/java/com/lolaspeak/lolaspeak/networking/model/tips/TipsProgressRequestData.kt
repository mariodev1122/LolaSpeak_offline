package com.lolaspeak.lolaspeak.networking.model.tips

import com.google.gson.annotations.SerializedName

data class TipsProgressRequestData(
    val completed: Boolean,
    @SerializedName("journey_unit")
    val journeyUnitId: Int?,
    @SerializedName("tip")
    val tipId: Int
)
