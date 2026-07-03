package com.lolaspeak.lolaspeak.modules.phrasepacklist.model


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
)
