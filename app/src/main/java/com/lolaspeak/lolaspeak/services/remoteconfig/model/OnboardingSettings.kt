package com.lolaspeak.lolaspeak.services.remoteconfig.model

data class OnboardingSettings(
    val onboardingEpisodeID: String = "",
    val permissionsWizardID: String = "",
    val prepareReviewWizardID: String = "",
    val reviewEpisodeID: String = "",
    val startPracticeWizardID: String = "",
    val timeToSeek: Int = 0
) {
    constructor() : this(
        onboardingEpisodeID = "",
        reviewEpisodeID = "",
        permissionsWizardID = "",
        prepareReviewWizardID = "",
        startPracticeWizardID = "",
        timeToSeek = 0,
    )
}
