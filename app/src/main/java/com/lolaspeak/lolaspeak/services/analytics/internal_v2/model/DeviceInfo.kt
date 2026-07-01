package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class DeviceInfo(
    val network: String = "",
    val manufacturer: String,
    val model: String,
    @SerializedName("os_version")
    val osVersion: String,
    @SerializedName("screen_width_inch")
    val screenWidthInch: Float = 0f,
    @SerializedName("screen_height_inch")
    val screenHeightInch: Float = 0f,
    @SerializedName("core_frequencies")
    val coreFrequencies: List<Int> = emptyList(),
)
