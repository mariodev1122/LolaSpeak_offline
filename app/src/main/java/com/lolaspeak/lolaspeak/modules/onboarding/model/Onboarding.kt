package com.lolaspeak.lolaspeak.modules.onboarding.model

import com.lolaspeak.lolaspeak.R

enum class Onboarding {
    INTRO,
    REVIEW;

    private var episodeItem: OnboardingEpisodeItem? = null

    fun setData(episodeItem: OnboardingEpisodeItem) {
        this.episodeItem = episodeItem
    }

    val data: OnboardingEpisodeItem
        get() = episodeItem!!

    val fileName: Int
        get() = when (this) {
            INTRO -> R.raw.onboarding_intro
            REVIEW -> R.raw.onboarding_review
        }

    val timeOffset: Int
        get() = if (this == REVIEW) {
            (INTRO.data.duration * 1000).toInt()
        } else {
            0
        }

    fun fullDuration(): Int =
        ((INTRO.data.duration + REVIEW.data.duration) * 1000).toInt()

    companion object {
        fun introMapToReview(map: HashMap<Int, String>, offset: Int): HashMap<Int, String> {
            val result = HashMap<Int, String>()
            for ((key, value) in map) {
                result[key - offset] = value
            }
            return result
        }
    }
}
