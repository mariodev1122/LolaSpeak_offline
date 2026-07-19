package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName

data class FreeSpeakingHintRequest(
    @SerializedName("topic_id")
    val topicId: Int,
    val message: String,
    val task: String
)
