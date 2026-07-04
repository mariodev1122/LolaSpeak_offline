package com.lolaspeak.lolaspeak.modules.leaderboard.model

import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague

data class LeaderboardLeagueItem(
    val current: Boolean,
    val image: String,
    val name: String
) {
    constructor(model: LeaderboardLeague) : this(
        name = model.name,
        image = model.image.orEmpty(),
        current = model.current,
    )
}
