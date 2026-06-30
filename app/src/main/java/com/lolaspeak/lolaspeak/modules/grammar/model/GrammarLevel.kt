package com.lolaspeak.lolaspeak.modules.grammar.model

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarLevel as NetworkGrammarLevel

data class GrammarLevel(
    val id: Int,
    val name: String,
    val progress: Float,
) {
    constructor(level: NetworkGrammarLevel) : this(
        id = level.id,
        name = level.name,
        progress = if (level.total == 0) 0f else level.completed.toFloat() / level.total,
    )
}
