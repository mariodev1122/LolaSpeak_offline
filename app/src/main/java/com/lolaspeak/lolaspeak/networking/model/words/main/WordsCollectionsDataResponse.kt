package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsCollectionsDataResponse(
    val categories: List<WordsCategory>,
    @SerializedName("user_categories")
    val userPacks: List<WordsUserPack>,
)
