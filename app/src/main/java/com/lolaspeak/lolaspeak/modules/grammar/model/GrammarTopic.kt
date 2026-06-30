package com.lolaspeak.lolaspeak.modules.grammar.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest

data class GrammarTopic(
    val available: Boolean,
    val completed: Int,
    val exercises: List<GrammarExercise>,
    val id: Int,
    val isExpanded: Boolean,
    val name: String,
    val total: Int
)
