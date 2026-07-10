package com.lolaspeak.lolaspeak.networking.model.cancelsubscription

import com.google.gson.annotations.SerializedName

data class CancelSubscriptionFeedbackData(
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("device_model")
    val deviceModel: String,
    @SerializedName("os_version")
    val osVersion: String,
    val platform: String = "ANDROID",
    val reasons: List<String>,
    val source: String,
    val text: String
)
