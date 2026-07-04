package com.lolaspeak.lolaspeak.modules.speak.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakReadingChat

data class SpeakListItem(
    val available: Boolean,
    val completed: Boolean,
    val completedCount: Int,
    val coverImage: String,
    val hasLoscar: Boolean,
    val id: Int,
    val level: String,
    val position: Int,
    val subtitle: String,
    val title: String,
    val titleImage: String,
    val totalCount: Int,
    val type: SpeakPracticeType
) {
    constructor(model: FreeSpeakingTopicItem, available: Boolean, position: Int) : this(
        id = model.id,
        title = model.description.orEmpty(),
        subtitle = "",
        coverImage = model.image.orEmpty(),
        titleImage = "",
        level = "",
        available = available,
        completed = model.progress?.completed == true,
        completedCount = 0,
        totalCount = 0,
        hasLoscar = false,
        type = SpeakPracticeType.FREE_SPEAKING,
        position = position,
    )

    constructor(model: SpeakReadingChat) : this(
        id = model.id,
        title = model.partner.name,
        subtitle = model.title,
        coverImage = model.partner.cover.orEmpty(),
        titleImage = "",
        level = model.level,
        available = model.available,
        completed = model.completed,
        completedCount = 0,
        totalCount = 0,
        hasLoscar = false,
        type = SpeakPracticeType.READING_CHATS,
        position = 0,
    )

    constructor(model: Course) : this(
        id = model.id,
        title = "",
        subtitle = "",
        coverImage = model.coverImage.orEmpty(),
        titleImage = model.titleImage.orEmpty(),
        level = "",
        available = model.available,
        completed = model.completed,
        completedCount = model.completedEpisodesCount,
        totalCount = model.episodesCount,
        hasLoscar = model.hasLoscar,
        type = SpeakPracticeType.EXPERIENCES,
        position = 0,
    )

    constructor(model: PhrasePack) : this(
        id = model.id,
        title = model.title,
        subtitle = "",
        coverImage = model.cover.orEmpty(),
        titleImage = "",
        level = model.level,
        available = model.available,
        completed = model.completed,
        completedCount = 0,
        totalCount = 0,
        hasLoscar = false,
        type = SpeakPracticeType.PRONUNCIATION,
        position = 0,
    )
}
