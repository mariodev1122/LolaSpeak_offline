package com.lolaspeak.lolaspeak.modules.watch.model

data class WatchPackItemVideo(
    val coverImage: String,
    val coverShape: WatchPackItemCoverShape,
    val duration: String,
    val name: String,
    val packId: Int,
    val tipId: Int,
    val type: WatchPackItemType,
)
