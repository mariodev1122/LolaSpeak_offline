package com.lolaspeak.lolaspeak.modules.journeysectionslist.model

data class JourneySectionsListItem(
    val completedLessons: Int,
    val description: String,
    val id: Int,
    val image: String,
    val name: String,
    val position: Int,
    val state: State,
    val totalLessons: Int,
) {
    enum class State {
        COMPLETED,
        CURRENT,
        LOCKED,
    }
}
