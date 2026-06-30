package com.lolaspeak.lolaspeak.modules.wordscollectionlist.model

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack

data class WordsCollectionListItem(
    val id: Int,
    val title: String,
    val emoji: String,
    val type: Type,
    val position: Int,
) {
    constructor(model: WordsUserPack, position: Int) : this(
        id = model.id,
        title = model.title,
        emoji = model.emoji.orEmpty(),
        type = Type.USER_PACK,
        position = position,
    )

    enum class Type {
        NEW_ITEM,
        FAVORITES,
        USER_PACK
    }
}
