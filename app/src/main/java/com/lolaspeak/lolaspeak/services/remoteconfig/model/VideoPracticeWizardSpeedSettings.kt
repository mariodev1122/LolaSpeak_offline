package com.lolaspeak.lolaspeak.services.remoteconfig.model


data class VideoPracticeWizardSpeedSettings(
    val countOfPossibleShows: Int = 1,
    val phrasesCountToShowWizardAfter: Int = 3,
    val wordsCountInPhraseToCountIt: Int = 3
)
