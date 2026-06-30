package com.lolaspeak.lolaspeak.modules.streakaward.model

enum class StreaksReachedGoalType {
    VIDEOS,
    ICONS,
    FREEZES;

    companion object {
        fun parse(type: String?): StreaksReachedGoalType = when (type?.uppercase()) {
            VIDEOS.name -> VIDEOS
            ICONS.name -> ICONS
            FREEZES.name -> FREEZES
            else -> FREEZES
        }
    }
}
