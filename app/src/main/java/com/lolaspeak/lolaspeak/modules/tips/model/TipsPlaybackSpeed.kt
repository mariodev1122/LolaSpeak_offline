package com.lolaspeak.lolaspeak.modules.tips.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class TipsPlaybackSpeed(
    @DrawableRes val iconRes: Int,
    @StringRes val textRes: Int,
    val value: Float,
) {
    SLOW(R.drawable.ic_speed_slow, R.string.playback_speed_0_75x, 0.75f),
    NORMAL(R.drawable.ic_speed_normal, R.string.playback_speed_1x, 1.0f),
    FAST(R.drawable.ic_speed_fast, R.string.playback_speed_1_25x, 1.25f);

    val next: TipsPlaybackSpeed
        get() = when (this) {
            NORMAL -> SLOW
            SLOW -> FAST
            FAST -> NORMAL
        }
}
