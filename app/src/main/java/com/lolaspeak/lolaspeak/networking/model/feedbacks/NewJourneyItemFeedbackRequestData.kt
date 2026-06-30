package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName
data class NewJourneyItemFeedbackRequestData(
    val unit: Int,
    val item: Int,
    val text: String?,
    val rate: Int?,
    @SerializedName("current_global_position")
    val currentGlobalPosition: Int,
    @SerializedName("episode_tips")
    val episodeTips: Boolean,
    val skipped: Boolean,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("app_name")
    val appName: String,
    val platform: String = "ANDROID",
)
