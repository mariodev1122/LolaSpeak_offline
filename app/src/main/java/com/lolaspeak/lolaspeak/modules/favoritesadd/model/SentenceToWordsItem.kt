package com.lolaspeak.lolaspeak.modules.favoritesadd.model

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
)
