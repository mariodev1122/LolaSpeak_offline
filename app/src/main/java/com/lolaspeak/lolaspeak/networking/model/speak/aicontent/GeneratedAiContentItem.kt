package com.lolaspeak.lolaspeak.networking.model.speak.aicontent


data class GeneratedAiContentItem(
    val completed: Boolean,
    val id: Int,
    val ids: List<Int>?,
    val progress: GeneratedAiContentItemProgress,
    val started: Boolean
)
