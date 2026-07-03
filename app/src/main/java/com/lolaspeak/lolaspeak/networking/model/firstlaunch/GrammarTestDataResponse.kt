package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class GrammarTestDataResponse(
    @SerializedName("grammar_test")
    val grammarTest: List<GrammarTestItem>
)
