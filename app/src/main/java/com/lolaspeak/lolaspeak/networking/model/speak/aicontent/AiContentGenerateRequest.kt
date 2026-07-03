package com.lolaspeak.lolaspeak.networking.model.speak.aicontent


data class AiContentGenerateRequest(
    val id: Int,
    val phrase: String,
    val topic: String
)
