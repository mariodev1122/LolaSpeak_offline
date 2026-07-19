package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class JourneyItemFeedbackRequestData(
    @SerializedName("unit_id")
    val unitId: Int,
    val type: String,
    val rate: Int,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("app_name")
    val appName: String,
    val platform: String = "ANDROID",
)
