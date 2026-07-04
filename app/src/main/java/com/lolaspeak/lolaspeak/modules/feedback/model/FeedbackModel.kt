package com.lolaspeak.lolaspeak.modules.feedback.model

data class FeedbackModel(
    val courseEmoji: String,
    val courseId: Int?,
    val courseText: String,
    val date: Long,
    val emoji: String,
    val episodeId: Int?,
    val text: String,
    val type: String,
    val uuid: String
)
