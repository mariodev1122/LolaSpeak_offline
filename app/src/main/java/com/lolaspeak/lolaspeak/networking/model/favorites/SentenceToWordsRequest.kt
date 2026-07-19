package com.lolaspeak.lolaspeak.networking.model.favorites

import com.google.gson.annotations.SerializedName

data class SentenceToWordsRequest(
    val sentence: String,
    @SerializedName("phrase_id")
    val phraseId: Int?,
    @SerializedName("english_level")
    val englishLevel: String?
)
