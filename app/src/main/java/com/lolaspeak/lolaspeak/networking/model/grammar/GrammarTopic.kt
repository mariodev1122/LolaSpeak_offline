package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest

data class GrammarTopic(
    val completed: Int,
    val id: Int,
    val items: List<GrammarExercise>,
    val locked: Boolean,
    val name: String,
    val total: Int
)
