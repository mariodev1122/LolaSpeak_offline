package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class ChatFeedbackRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("chat")
    val chatId: Int,
    @SerializedName("english_level")
    val englishLevel: String?,
    val platform: String,
    val rate: Int?,
    val text: String?
)
