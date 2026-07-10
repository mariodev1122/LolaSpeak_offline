package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultData as NetworkLeaderboardResultData
import kotlinx.parcelize.Parcelize

@Parcelize
data class LeaderboardResultData(
    val lowerLeague: LeaderboardResultLeague?,
    val newLeague: LeaderboardResultLeague,
    val position: Int,
    val upperLeague: LeaderboardResultLeague?,
    val user: LeaderboardResultUser,
    val zone: LeaderboardZone,
) : Parcelable {
    constructor(model: NetworkLeaderboardResultData) : this(
        newLeague = LeaderboardResultLeague(model.newLeague),
        upperLeague = model.upperLeague?.let { LeaderboardResultLeague(it) },
        lowerLeague = model.lowerLeague?.let { LeaderboardResultLeague(it) },
        user = LeaderboardResultUser(model.user),
        position = model.position,
        zone = LeaderboardZone.parse(model.zone),
    )
}
