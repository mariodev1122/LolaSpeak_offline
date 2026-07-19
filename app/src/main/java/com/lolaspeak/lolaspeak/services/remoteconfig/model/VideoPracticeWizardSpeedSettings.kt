package com.lolaspeak.lolaspeak.services.remoteconfig.model


data class VideoPracticeWizardSpeedSettings(
    val wordsCountInPhraseToCountIt: Int = 3,
    val phrasesCountToShowWizardAfter: Int = 3,
    val countOfPossibleShows: Int = 1,
)
