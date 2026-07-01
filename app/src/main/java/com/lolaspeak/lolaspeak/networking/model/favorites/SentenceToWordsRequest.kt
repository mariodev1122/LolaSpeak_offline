package com.lolaspeak.lolaspeak.networking.model.favorites

import com.google.gson.annotations.SerializedName

data class SentenceToWordsRequest(
    @SerializedName("english_level")
    val englishLevel: String?,
    @SerializedName("phrase_id")
    val phraseId: Int?,
    val sentence: String
)
