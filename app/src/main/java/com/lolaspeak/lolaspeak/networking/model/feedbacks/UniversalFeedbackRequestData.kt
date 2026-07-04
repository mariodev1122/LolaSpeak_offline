package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class UniversalFeedbackRequestData(
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("container_id")
    val containerId: Int?,
    @SerializedName("device_model")
    val deviceModel: String,
    @SerializedName("item_id")
    val itemId: Int,
    val kind: String,
    @SerializedName("os_version")
    val osVersion: String,
    val platform: String,
    val rate: Int,
    val reasons: List<String>,
    val text: String
)
