package com.lolaspeak.lolaspeak.modules.wordstolearn.model

import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem as NetworkWordsToLearnItem
import kotlin.random.Random

data class WordsToLearnItem(
    val audio: String,
    val id: Int,
    val translation: String,
    val word: String,
) {
    companion object {
        fun createEmptyModel(): WordsToLearnItem =
            WordsToLearnItem(
                audio = "",
                id = Random.nextInt(Int.MIN_VALUE, 0),
                translation = "",
                word = "",
            )
    }

    constructor(model: NetworkWordsToLearnItem, translationsEnabled: Boolean) : this(
        id = model.id,
        word = model.word,
        translation = if (translationsEnabled) {
            model.translation
        } else {
            model.description?.joinToString("\n").orEmpty()
        },
        audio = model.voiceOver.orEmpty(),
    )
}
