package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.google.gson.annotations.SerializedName

data class SelectWordsRequest(
    @SerializedName("prepare_batch")
    val prepareBatch: Boolean,
    val words: List<WordSelectionAnswer>
)
