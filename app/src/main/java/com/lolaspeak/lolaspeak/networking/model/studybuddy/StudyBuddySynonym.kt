package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.google.gson.annotations.SerializedName

data class StudyBuddySynonym(
    val id: Int,
    val localized: StudyBuddyLocalized,
    @SerializedName("voice_over")
    val voiceOver: String,
    val word: String
)
