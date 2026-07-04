package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class PhrasePack(
    val available: Boolean,
    val categories: List<Integer>,
    val completed: Boolean,
    @SerializedName("completed_phrases_count")
    val completedPhrasesCount: Int,
    val cover: String?,
    val description: String?,
    val id: Int,
    val level: String,
    @SerializedName("phrases_count")
    val phrasesCount: Int,
    val title: String
)
