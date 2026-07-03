package com.lolaspeak.lolaspeak.modules.words.model


data class WordsCategory(
    val id: Int,
    val packs: List<WordsPack>,
    val title: String
)
