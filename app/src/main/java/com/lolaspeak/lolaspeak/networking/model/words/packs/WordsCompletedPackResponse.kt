package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.google.gson.annotations.SerializedName

data class WordsCompletedPackResponse(
    val completed: List<WordsProgressPackItem>,
    @SerializedName("practice_available")
    val practiceAvailable: Boolean,
    @SerializedName("seconds_next_practice")
    val secondsNextPractice: Long,
    @SerializedName("success_train_count")
    val successTrainCount: Int
)
