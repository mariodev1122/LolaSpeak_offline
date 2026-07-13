package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarSpeakingPhrase(
    val content: GrammarSpeakingPhraseContent,
    @SerializedName("content_type")
    val contentType: GrammarSpeakingPhraseContentKind,
    val id: Int,
    @SerializedName("is_users_phrase")
    val isUsersPhrase: Boolean,
    val progress: GrammarSpeakingPhraseProgress?
)
