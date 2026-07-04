package com.lolaspeak.lolaspeak.modules.inbox.model

data class InboxItem(
    val tipId: Int,
    var title: String,
    var description: String,
    var imageUrl: String,
    val isViewed: Boolean
)
