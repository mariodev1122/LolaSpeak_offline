package com.lolaspeak.lolaspeak.networking.model.pronunciation

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class PronunciationPhrasesData(
    val data: List<PronunciationPhrase>,
    @SerializedName("transcription_elements")
    val transcriptionElements: List<TranscriptionElement>
)
