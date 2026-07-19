package com.lolaspeak.lolaspeak.modules.watch.model

data class WatchPackItemVideo(
    val tipId: Int,
    val packId: Int,
    val name: String,
    val coverImage: String,
    val coverShape: WatchPackItemCoverShape,
    val duration: String,
    val isCompleted: Boolean,
    val isViewed: Boolean,
    val isAvailable: Boolean,
    val isSeeMoreItem: Boolean = false,
    val type: WatchPackItemType,
)
