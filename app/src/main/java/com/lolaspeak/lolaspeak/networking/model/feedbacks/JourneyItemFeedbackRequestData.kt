package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class JourneyItemFeedbackRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName("app_version")
    val appVersion: String,
    val platform: String,
    val rate: Int,
    val type: String,
    @SerializedName("unit_id")
    val unitId: Int
)
