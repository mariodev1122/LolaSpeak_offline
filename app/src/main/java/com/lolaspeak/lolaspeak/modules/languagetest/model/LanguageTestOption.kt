package com.lolaspeak.lolaspeak.modules.languagetest.model

import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItemOption
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItemOption

data class LanguageTestOption(
    val correctPosition: Int?,
    val id: String,
    val image: String,
    val isCorrect: Boolean?,
    val selected: Boolean,
    val text: String,
    val type: LanguageTestOptionType
) {
    constructor(item: GrammarTestItemOption, type: LanguageTestOptionType, selected: Boolean) : this(
        id = item.id,
        type = type,
        text = item.text,
        image = item.emoji.orEmpty(),
        isCorrect = false,
        correctPosition = null,
        selected = selected,
    )

    constructor(item: LexicalTestItemOption, type: LanguageTestOptionType, selected: Boolean) : this(
        id = item.id.toString(),
        type = type,
        text = item.word.orEmpty(),
        image = item.image.orEmpty(),
        isCorrect = item.isCorrect,
        correctPosition = item.correctPosition,
        selected = selected,
    )
}
