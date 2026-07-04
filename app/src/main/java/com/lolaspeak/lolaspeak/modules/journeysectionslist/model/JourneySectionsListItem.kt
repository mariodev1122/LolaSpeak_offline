package com.lolaspeak.lolaspeak.modules.journeysectionslist.model

import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItem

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

    constructor(model: JourneySectionsItem) : this(
        id = model.id,
        name = "Section ${model.position}",
        image = model.image.orEmpty(),
        position = model.position,
        description = model.description.orEmpty(),
        totalLessons = model.progress.total,
        completedLessons = model.progress.completed,
        state = if (model.progress.isCompleted) State.COMPLETED else State.LOCKED,
    )
}
