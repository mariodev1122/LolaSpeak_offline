package com.lolaspeak.lolaspeak.modules.phrasepacklist.model

import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack

data class PhrasePackListItem(
    val available: Boolean,
    val categories: List<Integer>,
    val completed: Boolean,
    val completedPhrasesCount: Int,
    val cover: String,
    val id: Int,
    val level: String,
    val phrasesCount: Int,
    val position: Int,
    val title: String
) {
    constructor(pack: PhrasePack, position: Int) : this(
        id = pack.id,
        title = pack.title,
        cover = pack.cover.orEmpty(),
        categories = pack.categories,
        level = pack.level,
        phrasesCount = pack.phrasesCount,
        completedPhrasesCount = pack.completedPhrasesCount,
        available = pack.available,
        completed = pack.completed,
        position = position,
    )
}
