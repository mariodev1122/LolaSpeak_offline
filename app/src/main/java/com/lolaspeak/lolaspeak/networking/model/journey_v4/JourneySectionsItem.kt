package com.lolaspeak.lolaspeak.networking.model.journey_v4


data class JourneySectionsItem(
    val description: String?,
    val id: Int,
    val image: String?,
    val name: String,
    val position: Int,
    val progress: JourneySectionsItemProgress
)
