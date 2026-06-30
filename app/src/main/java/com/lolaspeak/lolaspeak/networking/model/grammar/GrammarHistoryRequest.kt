package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarHistoryRequest(
    @SerializedName("grammar_program")
    val grammarProgram: Int,
    @SerializedName("item_id")
    val itemId: Int,
    @SerializedName("item_type")
    val itemType: GrammarExerciseType
)
