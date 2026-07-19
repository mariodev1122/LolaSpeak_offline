package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class ChatFeedbackRequestData(
    @SerializedName("chat")
    val chatId: Int,
    val text: String?,
    val rate: Int?,
    @SerializedName("english_level")
    val englishLevel: String?,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("app_name")
    val appName: String,
    val platform: String = "ANDROID",
)
