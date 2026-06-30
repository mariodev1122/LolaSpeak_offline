package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord

data class StudyBuddyNewWordsTestProperties(
    val advancedFiltering: Boolean,
    val results: List<StudyBuddyWordResult>,
    val words: List<StudyBuddyWord>
)
