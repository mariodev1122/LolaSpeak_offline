package com.lolaspeak.lolaspeak.modules.custompractice.model

data class AiContentDisplayData(
    val image: String,
    val title: String,
    val type: AiContentType,
    val started: Boolean = false,
    val completed: Int = 0,
    val total: Int = 0,
)
