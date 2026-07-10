package com.lolaspeak.lolaspeak.modules.custompractice.model

data class SearchPromptItem(
    val contentDisplayData: AiContentDisplayData?,
    val isContentItem: Boolean,
    val promptText: String
)
