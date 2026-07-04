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
        coverShape = parseItemCoverShape(data.coverShape),
        id = data.id,
        isWholeCollection = data.isWholeCollection,
        name = data.title,
        totalCount = data.totalCount,
        type = parseItemType(data.meta.orEmpty()),
        videos = data.items.map { preview ->
            preview.toWatchPackItemVideo(
                data.id,
                parseItemCoverShape(data.coverShape.orEmpty()),
                parseItemType(data.meta.orEmpty()),
            )
        },
        youtubeVideo = YoutubeVideo("", 0, ""),
    )

    companion object {
        private const val ITEM_TYPE_GIFTS = "gifts"
        private const val ITEM_COVER_SHAPE_SQUARED = "square"

        fun parseItemType(itemType: String): WatchPackItemType =
            if (itemType.equals(ITEM_TYPE_GIFTS, ignoreCase = true)) {
                WatchPackItemType.GIFTS
            } else {
                WatchPackItemType.NORMAL
            }

        fun parseItemCoverShape(itemCoverShape: String): WatchPackItemCoverShape =
            if (itemCoverShape.equals(ITEM_COVER_SHAPE_SQUARED, ignoreCase = true)) {
                WatchPackItemCoverShape.SQUARE
            } else {
                WatchPackItemCoverShape.ROUND
            }

        private fun WatchVideoPreview.toWatchPackItemVideo(
            packId: Int,
            coverShape: WatchPackItemCoverShape,
            type: WatchPackItemType,
        ): WatchPackItemVideo = WatchPackItemVideo(
            tipId = id,
            packId = packId,
            name = name.orEmpty(),
            coverImage = coverImage.orEmpty(),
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
