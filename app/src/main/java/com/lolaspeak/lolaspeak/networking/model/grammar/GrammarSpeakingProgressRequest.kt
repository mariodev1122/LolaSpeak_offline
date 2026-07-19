package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarSpeakingProgressRequest(
    @SerializedName("recognized_string")
    val recognizedString: String,
    val quality: Int
)
