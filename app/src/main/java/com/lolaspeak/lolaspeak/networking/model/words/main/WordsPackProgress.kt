package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsPackProgress(
    val completed: Int,
    @SerializedName("in_progress")
    val inProgress: Int,
    val total: Int
)
