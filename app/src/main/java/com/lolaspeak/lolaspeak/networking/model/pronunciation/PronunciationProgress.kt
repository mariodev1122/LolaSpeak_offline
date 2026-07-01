package com.lolaspeak.lolaspeak.networking.model.pronunciation

import com.google.gson.annotations.SerializedName

data class PronunciationProgress(
    @SerializedName("pronunciation_quality")
    val pronunciationQuality: Float,
    @SerializedName("audio_file")
    val audioFile: String?,
    val results: List<PronunciationResult>,
    @SerializedName("phonemes_probabilities")
    val phonemesProbabilities: List<Float>,
    @SerializedName("english_level")
    val englishLevel: String,
)
