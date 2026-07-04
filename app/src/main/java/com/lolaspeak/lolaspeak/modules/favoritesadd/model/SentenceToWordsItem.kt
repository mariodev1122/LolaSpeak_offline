package com.lolaspeak.lolaspeak.modules.favoritesadd.model

import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem

data class SentenceToWordsItem(
    val description: String,
    val favorites: Boolean,
    var isAdded: Boolean = false,
    val id: Int,
    val lemmaBase: String,
    val lemmaType: String,
    val positionInData: Int,
    val transcription: String,
    val translation: String,
    val voiceOver: String,
    val word: String,
) {
    constructor(model: SentenceToWordsResponseItem, positionInData: Int) : this(
        id = model.lemma?.id ?: model.id,
        favorites = model.favorites,
        word = model.word,
        lemmaBase = model.lemma?.base.orEmpty(),
        lemmaType = model.lemma?.type.orEmpty(),
        transcription = model.transcription.orEmpty(),
        translation = model.translation.orEmpty(),
        voiceOver = model.voiceOver.orEmpty(),
        description = model.description?.joinToString("\n").orEmpty(),
        positionInData = positionInData,
    )
}
