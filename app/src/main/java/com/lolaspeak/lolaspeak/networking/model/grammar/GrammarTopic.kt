package com.lolaspeak.lolaspeak.networking.model.grammar


data class GrammarTopic(
    val completed: Int,
    val id: Int,
    val items: List<GrammarExercise>,
    val locked: Boolean,
    val name: String,
    val total: Int
)
