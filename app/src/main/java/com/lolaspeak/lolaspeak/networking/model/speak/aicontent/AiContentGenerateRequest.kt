package com.lolaspeak.lolaspeak.networking.model.speak.aicontent


data class AiContentGenerateRequest(
    val id: Integer,
    val phrase: String,
    val topic: String
)
