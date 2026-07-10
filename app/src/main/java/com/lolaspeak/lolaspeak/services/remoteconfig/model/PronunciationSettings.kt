package com.lolaspeak.lolaspeak.services.remoteconfig.model

data class PronunciationSettings(
    val beginnerSensitivity: Int = 50,
    val endOfSpeechTimeout: Long = 2000,
    val phonemesPerSecond: Int = 7,
    val sensitivity: Int = 80
)
