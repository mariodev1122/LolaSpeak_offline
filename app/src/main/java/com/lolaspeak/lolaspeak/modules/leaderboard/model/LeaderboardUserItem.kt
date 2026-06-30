package com.lolaspeak.lolaspeak.modules.leaderboard.model

import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUser

data class LeaderboardUserItem(
    val id: Int,
    val avatar: String,
    val name: String,
    val xp: Int,
    val zone: LeaderboardZone,
    val me: Boolean,
    val position: Int,
    val isZoneItem: Boolean,
    var topColorFraction: Float = 0f,
    var bottomColorFraction: Float = 0f,
) {
    constructor(model: LeaderboardUser) : this(
        id = model.userId,
        avatar = model.avatar.orEmpty(),
        name = model.username.orEmpty(),
        xp = model.xp,
        zone = LeaderboardZone.parse(model.zone),
        me = model.me,
        position = model.userPosition,
        isZoneItem = false,
    )

    constructor(id: Int, zone: LeaderboardZone) : this(
        id = id,
        avatar = "",
        name = "",
        xp = 0,
        zone = zone,
        me = false,
        position = 0,
        isZoneItem = true,
    )
}
