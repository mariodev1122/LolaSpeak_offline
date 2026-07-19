package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class ReadingChatPreviewProgress(
    @SerializedName("english_level")
    val englishLevel: String,
    @SerializedName("is_guided_speaking")
    val isGuidedSpeaking: Boolean,
    val quality: Float,
    val completed: Boolean
)
