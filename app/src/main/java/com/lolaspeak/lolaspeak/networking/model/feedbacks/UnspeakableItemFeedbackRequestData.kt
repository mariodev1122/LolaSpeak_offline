package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class UnspeakableItemFeedbackRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName("app_version")
    val appVersion: String,
    val pack: Int?,
    val platform: String,
    val rate: Int?,
    val words: List<Int?>?
)
