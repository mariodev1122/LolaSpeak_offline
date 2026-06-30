package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.facebook.appevents.iap.InAppPurchaseConstants

data class StudyBuddyDataResponse(
    val phrases: List<StudyBuddyPhrase>,
    val words: List<StudyBuddyWord>
)
