package com.lolaspeak.lolaspeak.modules.leaderboard.model

enum class LeaderboardZone {
    PROMOTION,
    MIDDLE,
    DEMOTION;

    companion object {
        fun parse(value: String): LeaderboardZone = when (value) {
            "PROMOTION" -> PROMOTION
            "DEMOTION" -> DEMOTION
            else -> MIDDLE
        }
    }
}
