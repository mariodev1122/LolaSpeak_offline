package com.lolaspeak.lolaspeak.modules.freespeaking.model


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
}
