package com.lolaspeak.lolaspeak.networking.model.grammar


data class GrammarExercise(
    val id: Int,
    val started: Boolean,
    val state: GrammarExerciseState,
    val type: GrammarExerciseType
)
