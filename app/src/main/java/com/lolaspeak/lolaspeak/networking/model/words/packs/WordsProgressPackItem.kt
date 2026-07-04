package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.google.gson.annotations.SerializedName

data class WordsProgressPackItem(
    val completed: Boolean,
    val description: List<String>?,
    val id: Int,
    @SerializedName("mistake_total")
    val mistakeTotal: Int,
    @SerializedName("train_total")
    val trainTotal: Int,
    val transcription: String,
    val translation: String,
    @SerializedName("voice_over")
    val voiceOver: String?,
    val word: String
)
