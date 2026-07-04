package com.lolaspeak.lolaspeak.networking.model.speak


data class SpeakReadingChat(
    val available: Boolean,
    val completed: Boolean,
    val cover: String?,
    val id: Int,
    val level: String,
    val partner: SpeakReadingChatPartner,
    val theme: String,
    val title: String
)
