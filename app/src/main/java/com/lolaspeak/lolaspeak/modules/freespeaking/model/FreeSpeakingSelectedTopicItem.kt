package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem

data class FreeSpeakingSelectedTopicItem(
    val available: Boolean,
    val categoryImage: String,
    val categoryName: String,
    val categorySmallImage: String,
    val completed: Boolean,
    val description: String,
    val goalsCount: Int,
    val goalsPassed: Int,
    val id: Int,
    val image: String,
    val smallImage: String,
    val started: Boolean
) {
    constructor(
        model: FreeSpeakingTopicItem,
        freeSpeakingCategory: FreeSpeakingCategory?,
        available: Boolean,
    ) : this(
        id = model.id,
        image = model.image.orEmpty(),
        smallImage = model.smallImage.orEmpty(),
        categoryImage = freeSpeakingCategory?.image.orEmpty(),
        categorySmallImage = freeSpeakingCategory?.smallImage.orEmpty(),
        description = model.description.orEmpty(),
        categoryName = freeSpeakingCategory?.name.orEmpty(),
        goalsCount = model.goalsCount,
        goalsPassed = model.progress?.goalsPassed ?: 0,
        started = model.progress != null,
        completed = model.progress?.completed == true,
        available = available,
    )
}
