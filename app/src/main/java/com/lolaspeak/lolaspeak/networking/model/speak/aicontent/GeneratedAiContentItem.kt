package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest

data class GeneratedAiContentItem(
    val completed: Boolean,
    val id: Int,
    val ids: List<Integer>,
    val progress: GeneratedAiContentItemProgress,
    val started: Boolean
)
