package com.lolaspeak.lolaspeak.services.remoteconfig.model

import androidx.media3.exoplayer.ExoPlayer

data class PronunciationSettings(
    val beginnerSensitivity: Int = 50,
    val endOfSpeechTimeout: Long = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS,
    val phonemesPerSecond: Int = 7,
    val sensitivity: Int = 80
) {
    constructor() : this(
        endOfSpeechTimeout = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS,
        phonemesPerSecond = 7,
        sensitivity = 80,
        beginnerSensitivity = 50,
    )
}
