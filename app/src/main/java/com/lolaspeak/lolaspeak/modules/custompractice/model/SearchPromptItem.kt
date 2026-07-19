package com.lolaspeak.lolaspeak.modules.custompractice.model

data class SearchPromptItem(
    val promptText: String,
    val isContentItem: Boolean,
    val contentDisplayData: AiContentDisplayData?
)
