package com.lolaspeak.lolaspeak.networking.model.pronunciation

import com.google.gson.annotations.SerializedName

data class PronunciationPhrase(
    val audio: String?,
    @SerializedName("cover_image")
    val coverImage: String?,
    @SerializedName("cover_video")
    val coverVideo: String?,
    val id: Int,
    val progress: PronunciationProgress?,
    val text: String,
    val transcription: String,
    val translation: String
)
