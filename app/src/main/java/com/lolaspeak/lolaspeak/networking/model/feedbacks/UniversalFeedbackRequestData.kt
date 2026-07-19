package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class UniversalFeedbackRequestData(
    val reasons: List<String>,
    val text: String,
    val rate: Int,
    @SerializedName("item_id")
    val itemId: Int,
    @SerializedName("container_id")
    val containerId: Int?,
    @SerializedName("os_version")
    val osVersion: String,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("device_model")
    val deviceModel: String,
    val kind: String,
    val platform: String = "ANDROID",
)
