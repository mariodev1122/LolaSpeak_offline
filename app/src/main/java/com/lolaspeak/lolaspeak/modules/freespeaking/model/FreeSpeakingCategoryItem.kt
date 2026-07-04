package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory

data class FreeSpeakingCategoryItem(
    val completedTopics: Int,
    val id: Int,
    val image: String,
    val isMyTopicsItem: Boolean,
    val name: String,
    val totalTopics: Int,
) {
    companion object {
        fun createMyTopicsItem(): FreeSpeakingCategoryItem =
            FreeSpeakingCategoryItem(
                completedTopics = 0,
                id = 0,
                image = "",
                isMyTopicsItem = true,
                name = "",
                totalTopics = 0,
            )
    }

    constructor(model: FreeSpeakingCategory) : this(
        id = model.id,
        name = model.name,
        image = model.image.orEmpty(),
        totalTopics = model.progress?.total ?: 0,
        completedTopics = model.progress?.completed ?: 0,
        isMyTopicsItem = false,
    )
}
