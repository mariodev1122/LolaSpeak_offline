package com.lolaspeak.lolaspeak.networking.model.journey


data class JourneyUnit(
    val id: Int,
    val name: String?,
    val completed: Boolean,
    val items: List<JourneyUnitItem>
)
