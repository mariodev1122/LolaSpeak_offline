package com.lolaspeak.lolaspeak.networking.model.favorites

import com.google.gson.annotations.SerializedName

data class SentenceToWordsResponseItem(
    val id: Int,
    val favorites: Boolean,
    val word: String,
    val lemma: Lemma?,
    val transcription: String?,
    val translation: String?,
    @SerializedName("voice_over")
    val voiceOver: String?,
    val description: List<String>?,
) {
    data class Lemma(
        @SerializedName("ruby_base")
        val base: String,
        val type: String?,
        val id: Int?,
    )
}
