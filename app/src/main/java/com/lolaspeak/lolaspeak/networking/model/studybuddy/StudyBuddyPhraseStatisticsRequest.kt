package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.google.gson.annotations.SerializedName

data class StudyBuddyPhraseStatisticsRequest(
    val action: String,
    val attempts: Int?,
    val correct: Int,
    @SerializedName("phrase_id")
    val phraseId: Int
)
