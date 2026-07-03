package com.lolaspeak.lolaspeak.modules.freespeaking.model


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
)
