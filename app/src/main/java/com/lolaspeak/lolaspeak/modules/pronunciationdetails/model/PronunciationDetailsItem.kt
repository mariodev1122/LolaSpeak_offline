package com.lolaspeak.lolaspeak.modules.pronunciationdetails.model

import com.facebook.appevents.iap.InAppPurchaseConstants

data class PronunciationDetailsItem(
    val word: String,
    val transcription: String,
    val transcriptionElements: List<TranscriptionElementItem>,
    var wordStartIndex: Int = 0,
    var wordEndIndex: Int = 0,
    var transcriptionStartIndex: Int = 0,
    var transcriptionEndIndex: Int = 0,
    var availableInFavorites: Boolean = false,
    var wordId: Int? = null,
)
