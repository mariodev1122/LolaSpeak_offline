package com.lolaspeak.lolaspeak.modules.inbox.model

data class InboxItem(
    val tipId: Int,
    val title: String,
    val description: String,
    val imageUrl: String,
    val isViewed: Boolean,
)
