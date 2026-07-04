package com.lolaspeak.lolaspeak.networking.model.journey


data class JourneyUnit(
    val completed: Boolean,
    val id: Int,
    val items: List<JourneyUnitItem>,
    val name: String?
)
