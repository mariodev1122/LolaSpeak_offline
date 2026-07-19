package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsUserPackDataResponse(
    val ok: Boolean,
    @SerializedName("category_id")
    val categoryId: Int
)
