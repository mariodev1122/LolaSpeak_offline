package com.lolaspeak.lolaspeak.modules.custompractice.model

data class AiContentDisplayData(
    val completed: Int,
    val image: String,
    val started: Boolean,
    val title: String,
    val total: Int,
    val type: AiContentType
)
