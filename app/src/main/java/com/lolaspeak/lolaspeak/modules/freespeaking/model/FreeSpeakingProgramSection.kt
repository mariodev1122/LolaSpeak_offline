package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramSection as NetworkFreeSpeakingProgramSection

data class FreeSpeakingProgramSection(
    val available: Boolean,
    val completed: Boolean,
    val expanded: Boolean,
    val id: Int,
    val image: String,
    val items: List<FreeSpeakingProgramItem>,
    val locked: Boolean,
    val name: String
) {
    constructor(
        model: NetworkFreeSpeakingProgramSection,
        expanded: Boolean,
        items: List<FreeSpeakingProgramItem>,
    ) : this(
        id = model.id,
        name = model.name,
        image = model.smallImage.orEmpty(),
        completed = model.completed,
        locked = model.locked,
        available = model.available,
        expanded = expanded,
        items = items,
    )
}
