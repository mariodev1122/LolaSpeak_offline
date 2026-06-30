package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class StudyBuddyVoiceOver(
    @SerializedName("phrase_type")
    val phraseType: String,
    val phrases: List<StudyBuddyVoiceOverVariant>
)
