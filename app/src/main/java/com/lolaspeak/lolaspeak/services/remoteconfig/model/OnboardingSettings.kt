package com.lolaspeak.lolaspeak.services.remoteconfig.model

data class OnboardingSettings(
    val onboardingEpisodeID: String = "",
    val reviewEpisodeID: String = "",
    val permissionsWizardID: String = "",
    val prepareReviewWizardID: String = "",
    val startPracticeWizardID: String = "",
    val timeToSeek: Int = 0,
)
