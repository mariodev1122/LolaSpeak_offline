package com.lolaspeak.lolaspeak.modules.freespeaking.model


data class FreeSpeakingCategoryItem(
    val completedTopics: Int,
    val id: Int,
    val image: String,
    val isMyTopicsItem: Boolean,
    val name: String,
    val totalTopics: Int
)
