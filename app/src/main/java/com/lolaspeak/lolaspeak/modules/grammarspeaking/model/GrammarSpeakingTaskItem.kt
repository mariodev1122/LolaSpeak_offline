package com.lolaspeak.lolaspeak.modules.grammarspeaking.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase

data class GrammarSpeakingTaskItem(
    val correct: Boolean,
    val id: Int,
    val recognizedText: String,
    val targetSentence: String,
    val textLocalized: String,
    val textSource: String,
    val textToShow: String,
) {
    constructor(phrase: GrammarSpeakingPhrase) : this(
        correct = phrase.progress.quality == 100,
        id = phrase.id,
        recognizedText = phrase.progress.recognizedText.ifEmpty { phrase.content.englishSentence },
        targetSentence = phrase.content.englishSentence,
        textLocalized = phrase.content.textLocalized,
        textSource = phrase.content.textSource,
        textToShow = phrase.content.textToShow,
    )
}
