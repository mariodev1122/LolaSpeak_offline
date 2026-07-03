package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarLevel(
    val completed: Int,
    val data: List<GrammarTopic>,
    val id: Int,
    @SerializedName("last_program")
    val lastProgram: Integer,
    val name: String,
    val total: Int
)
