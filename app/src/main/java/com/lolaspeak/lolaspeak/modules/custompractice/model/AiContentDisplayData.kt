package com.lolaspeak.lolaspeak.modules.custompractice.model

data class AiContentDisplayData(
    val completed: Int,
    val image: String,
    val started: Boolean,
    val title: String,
    val total: Int,
    val type: AiContentType
) {
    constructor(image: String, title: String, type: AiContentType) : this(
        image = image,
        title = title,
        type = type,
        started = false,
        completed = 0,
        total = 0,
    )
}
