package com.lolaspeak.lolaspeak.modules.reward.model

import androidx.annotation.RawRes
import com.lolaspeak.lolaspeak.R

enum class SmoothnessIntonationAudio(@RawRes val resId: Int) {
    CHOPPY(R.raw.choppy_audio_example),
    FLUENT(R.raw.fluent_audio_example),
    MONOTONE(R.raw.monotone_audio_example),
    EXPRESSIVE(R.raw.expressive_audio_example)
}
