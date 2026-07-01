package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsOffset(
    val id: Int,
    val title: String,
    @SerializedName("lower_offset")
    val lowerOffset: Int,
    @SerializedName("upper_offset")
    val upperOffset: Int?,
    @SerializedName("english_level")
    val englishLevel: String?,
    @SerializedName("is_current")
    val isCurrent: Boolean,
    val words: List<String>,
    @SerializedName("words_count")
    val wordsCount: Int,
    val learned: Int,
    @SerializedName("is_completed")
    val isCompleted: Boolean,
) {
    val analyticsDifficulty: String
        get() = "$lowerOffset - ${upperOffset ?: 0}"
}
