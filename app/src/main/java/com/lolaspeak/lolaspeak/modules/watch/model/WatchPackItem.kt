package com.lolaspeak.lolaspeak.modules.watch.model

import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchVideoPreview
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

data class WatchPackItem(
    val completedCount: Int,
    val coverShape: WatchPackItemCoverShape,
    val id: Int,
    val isWholeCollection: Boolean,
    val name: String,
    val totalCount: Int,
    val type: WatchPackItemType,
    val videos: List<WatchPackItemVideo>,
    val youtubeVideo: YoutubeVideo,
) {
    constructor(data: WatchPackData) : this(
        completedCount = data.completedCount,
        coverShape = parseCoverShape(data.coverShape),
        id = data.id,
        isWholeCollection = data.isWholeCollection,
        name = data.title,
        totalCount = data.totalCount,
        type = parseItemType(data.meta),
        videos = data.items.map { preview -> preview.toWatchPackItemVideo(data.id, parseCoverShape(data.coverShape), parseItemType(data.meta)) },
        youtubeVideo = YoutubeVideo("", 0, ""),
    )

    companion object {
        private fun parseCoverShape(value: String): WatchPackItemCoverShape =
            if (value.equals("square", ignoreCase = true)) {
                WatchPackItemCoverShape.SQUARE
            } else {
                WatchPackItemCoverShape.ROUND
            }

        private fun parseItemType(meta: String): WatchPackItemType =
            if (meta.equals("gifts", ignoreCase = true)) {
                WatchPackItemType.GIFTS
            } else {
                WatchPackItemType.NORMAL
            }

        private fun WatchVideoPreview.toWatchPackItemVideo(
            packId: Int,
            coverShape: WatchPackItemCoverShape,
            type: WatchPackItemType,
        ): WatchPackItemVideo = WatchPackItemVideo(
            tipId = id,
            packId = packId,
            name = name,
            coverImage = coverImage,
            coverShape = coverShape,
            duration = duration.toString(),
            isViewed = status.equals("viewed", ignoreCase = true) ||
                status.equals("completed", ignoreCase = true),
            isCompleted = status.equals("completed", ignoreCase = true),
            isAvailable = available,
            isSeeMoreItem = false,
            type = type,
        )
    }
}
