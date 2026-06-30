package com.lolaspeak.lolaspeak.networking.model.pronunciation

import com.google.gson.annotations.SerializedName

data class PronunciationProgressRequestData(
    @SerializedName("audio_file")
    var audioFile: String = "",
    @SerializedName("phrase")
    var phraseID: Int = -1,
    @SerializedName("pronunciation_quality")
    var quality: Float = 0f,
    @SerializedName("fluency_quality")
    var fluencyQuality: Float = 0f,
    @SerializedName("intonation_quality")
    var intonationQuality: Float = 0f,
    @SerializedName("chars_per_second")
    var charsPerSecond: Float = 0f,
    @SerializedName("journey_unit")
    val journeyUnitId: Int? = null,
    var results: List<PronunciationResult>? = null,
    @SerializedName("phonemes_probabilities")
    var phonemesProbabilities: List<Float>? = null,
    @SerializedName("english_level")
    var englishLevel: String = "",
)
