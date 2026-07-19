package com.lolaspeak.lolaspeak.networking.model.tips

import com.google.gson.annotations.SerializedName

data class TipsProgressRequestData(
    @SerializedName("tip")
    val tipId: Int,
    val completed: Boolean,
    @SerializedName("journey_unit")
    val journeyUnitId: Int?
)
