package com.lolaspeak.lolaspeak.modules.grammar.model

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarLevel as NetworkGrammarLevel
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTopic as NetworkGrammarTopic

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

data class GrammarTopic(
    val available: Boolean,
    val completed: Int,
    val exercises: List<GrammarExercise>,
    val id: Int,
    val isExpanded: Boolean,
    val name: String,
    val total: Int,
) {
    constructor(topic: NetworkGrammarTopic, isSubscribed: Boolean, isExpanded: Boolean) : this(
        available = !topic.locked || isSubscribed,
        completed = topic.completed,
        exercises = topic.items,
        id = topic.id,
        isExpanded = isExpanded,
        name = topic.name,
        total = topic.total,
    )
}
