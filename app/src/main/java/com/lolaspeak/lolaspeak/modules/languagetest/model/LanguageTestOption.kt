package com.lolaspeak.lolaspeak.modules.languagetest.model

data class LanguageTestOption(
    val correctPosition: Integer,
    val id: String,
    val image: String,
    val isCorrect: Boolean,
    val selected: Boolean,
    val text: String,
    val type: LanguageTestOptionType
)
