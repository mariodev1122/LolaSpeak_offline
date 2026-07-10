package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName

data class ChatPhraseProgressResponse(
    @SerializedName("chat_quality")
    val chatQuality: Float?,
    val completed: Boolean,
    @SerializedName("next_answer")
    val nextAnswer: ChatPhrase?,
    @SerializedName("next_phrases")
    val nextPhrases: List<ChatPhrase>?
)
