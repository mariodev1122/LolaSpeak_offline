package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class WordsToLearnDataResponse(
    val data: List<WordsToLearnItem>,
    @SerializedName("unspeakable_words_count")
    val unspeakableWordsCount: Int
)
