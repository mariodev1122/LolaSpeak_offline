package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class EpisodeFeedbackRequestData(
    @SerializedName("episode")
    val episodeId: Int,
    val text: String?,
    val rate: Int?
)
