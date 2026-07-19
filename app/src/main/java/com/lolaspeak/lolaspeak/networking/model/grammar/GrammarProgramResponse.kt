package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarProgramResponse(
    @SerializedName("last_level")
    val lastLevel: Int?,
    val data: List<GrammarLevel>
)
