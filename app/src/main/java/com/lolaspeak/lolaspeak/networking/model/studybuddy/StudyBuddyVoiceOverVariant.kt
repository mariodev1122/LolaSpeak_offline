package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.google.gson.annotations.SerializedName

data class StudyBuddyVoiceOverVariant(
    val text: String,
    @SerializedName("voice_over")
    val voiceOver: String
)
