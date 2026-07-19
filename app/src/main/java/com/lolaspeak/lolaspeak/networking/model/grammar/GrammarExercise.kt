package com.lolaspeak.lolaspeak.networking.model.grammar


data class GrammarExercise(
    val id: Int,
    val type: GrammarExerciseType,
    val state: GrammarExerciseState,
    val started: Boolean
)
