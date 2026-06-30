package com.lolaspeak.lolaspeak.modules.watch.model

data class WatchPackItemVideo(
    val tipId: Int,
    val packId: Int,
    val name: String,
    val coverImage: String,
    val coverShape: WatchPackItemCoverShape,
    val duration: String,
    val isViewed: Boolean,
    val isCompleted: Boolean,
    val isAvailable: Boolean,
    val isSeeMoreItem: Boolean,
    val type: WatchPackItemType,
)
