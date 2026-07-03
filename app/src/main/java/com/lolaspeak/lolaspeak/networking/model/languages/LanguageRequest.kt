package com.lolaspeak.lolaspeak.networking.model.languages

import com.google.gson.annotations.SerializedName

data class LanguageRequest(
    val language: Int,
    @SerializedName("set_onboarding_finished")
    val setOnboardingFinished: Boolean
)
