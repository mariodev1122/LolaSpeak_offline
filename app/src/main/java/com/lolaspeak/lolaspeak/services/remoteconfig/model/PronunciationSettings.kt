package com.lolaspeak.lolaspeak.services.remoteconfig.model

data class PronunciationSettings(
    val endOfSpeechTimeout: Long = 2000L,
    val phonemesPerSecond: Int = 7,
    val sensitivity: Int = 80,
    val beginnerSensitivity: Int = 50,
)
