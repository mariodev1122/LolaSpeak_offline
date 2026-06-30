package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class StudyBuddyWord(
    @SerializedName("from_progress")
    val fromProgress: Boolean,
    val id: Int,
    val localized: StudyBuddyLocalized,
    val synonyms: List<StudyBuddySynonym>,
    @SerializedName("voice_over")
    val voiceOver: String,
    val word: String
)
