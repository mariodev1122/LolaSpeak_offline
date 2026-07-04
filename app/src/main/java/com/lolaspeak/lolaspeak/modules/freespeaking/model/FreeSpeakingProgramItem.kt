package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramItem as NetworkFreeSpeakingProgramItem

data class FreeSpeakingProgramItem(
    val completed: Boolean,
    val description: String,
    val goalsCount: Int,
    val goalsPassed: Int,
    val id: Int,
    val image: String,
    val state: FreeSpeakingProgramItemState
) {
    constructor(
        model: NetworkFreeSpeakingProgramItem,
        state: FreeSpeakingProgramItemState,
    ) : this(
        id = model.id,
        description = model.description.orEmpty(),
        image = model.smallImage.orEmpty(),
        goalsCount = model.goalsCount,
        goalsPassed = model.progress?.goalsPassed ?: 0,
        completed = model.progress?.completed == true,
        state = state,
    )
}
