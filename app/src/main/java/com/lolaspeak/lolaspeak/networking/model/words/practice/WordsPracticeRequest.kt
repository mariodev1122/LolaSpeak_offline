package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

data class WordsPracticeRequest(
    @SerializedName("words_type")
    val wordsType: WordsCollectionKind? = null,
    @SerializedName("pack_id")
    val packId: Int? = null,
    val words: List<Integer>? = null,
)
