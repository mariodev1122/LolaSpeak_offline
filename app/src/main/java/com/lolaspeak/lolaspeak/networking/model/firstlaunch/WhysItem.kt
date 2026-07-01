package com.lolaspeak.lolaspeak.networking.model.firstlaunch

data class WhysItem(
    val id: Int,
    val title: String,
    val position: Int,
    val image: String?,
    val published: Boolean,
    val selected: Boolean?,
)
