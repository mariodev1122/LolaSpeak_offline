package com.lolaspeak.lolaspeak.modules.words.model

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCategory as NetworkWordsCategory

data class WordsCategory(
    val id: Int,
    val packs: List<WordsPack>,
    val title: String
) {
    constructor(model: NetworkWordsCategory, isSubscribed: Boolean) : this(
        id = model.id,
        title = model.title,
        packs = model.packs.map { WordsPack(it, isSubscribed, WordsCollectionKind.PACKS) },
    )
}
