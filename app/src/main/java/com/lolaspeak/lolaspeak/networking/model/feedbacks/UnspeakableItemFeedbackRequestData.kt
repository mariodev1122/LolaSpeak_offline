package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class UnspeakableItemFeedbackRequestData(
    val pack: Int?,
    val words: List<Int>?,
    val rate: Int?,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("app_name")
    val appName: String,
    val platform: String = "ANDROID",
)
