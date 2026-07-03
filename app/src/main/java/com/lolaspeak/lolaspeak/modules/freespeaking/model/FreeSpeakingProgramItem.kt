package com.lolaspeak.lolaspeak.modules.freespeaking.model


data class FreeSpeakingProgramItem(
    val completed: Boolean,
    val description: String,
    val goalsCount: Int,
    val goalsPassed: Int,
    val id: Int,
    val image: String,
    val state: FreeSpeakingProgramItemState
)
