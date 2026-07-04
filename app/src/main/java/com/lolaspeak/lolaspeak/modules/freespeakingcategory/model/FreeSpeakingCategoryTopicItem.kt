package com.lolaspeak.lolaspeak.modules.freespeakingcategory.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem

data class FreeSpeakingCategoryTopicItem(
    val available: Boolean,
    val completedTopics: Int,
    val description: String,
    val id: Int,
    val image: String,
    val totalTopics: Int
) {
    constructor(model: FreeSpeakingTopicItem, available: Boolean) : this(
        id = model.id,
        description = model.description.orEmpty(),
        image = model.smallImage.orEmpty(),
        totalTopics = model.goalsCount,
        completedTopics = model.progress?.goalsPassed ?: 0,
        available = available,
    )

    constructor(model: GeneratedAiChatItem, available: Boolean) : this(
        id = model.id,
        description = model.description,
        image = model.smallImage.orEmpty(),
        totalTopics = model.goalsCount,
        completedTopics = model.progress?.goalsPassed ?: 0,
        available = available,
    )
}
