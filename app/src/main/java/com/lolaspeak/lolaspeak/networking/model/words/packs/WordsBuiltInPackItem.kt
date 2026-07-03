package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.google.gson.annotations.SerializedName

data class WordsBuiltInPackItem(
    val completed: Boolean,
    val id: Int,
    @SerializedName("mistake_total")
    val mistakeTotal: Int,
    val pack: Int,
    val position: Int,
    @SerializedName("train_total")
    val trainTotal: Int,
    val word: WordsPackItemWord
)
