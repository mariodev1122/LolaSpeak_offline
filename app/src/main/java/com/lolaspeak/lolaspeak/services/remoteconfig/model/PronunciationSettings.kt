package com.lolaspeak.lolaspeak.services.remoteconfig.model

data class PronunciationSettings(
    val beginnerSensitivity: Int,
    val endOfSpeechTimeout: Long,
    val phonemesPerSecond: Int,
    val sensitivity: Int
)
