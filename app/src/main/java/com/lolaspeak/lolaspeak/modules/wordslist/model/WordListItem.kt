package com.lolaspeak.lolaspeak.modules.wordslist.model

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

data class WordListItem(
    val id: Int,
    val text: String,
    val trainTotal: Int,
    val mistakeTotal: Int,
    val completed: Boolean,
    val translation: String,
    val description: String,
    val voiceOver: String,
    val isAvailableForPractice: Boolean,
    val translationsEnabled: Boolean,
    val wordsCollectionKind: WordsCollectionKind,
    var isPlaying: Boolean = false,
    var showTopLine: Boolean = false,
)
