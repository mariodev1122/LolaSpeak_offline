package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import kotlinx.parcelize.Parcelize

@Parcelize
data class LeaderboardResultData(
    val lowerLeague: LeaderboardResultLeague,
    val newLeague: LeaderboardResultLeague,
    val position: Int,
    val upperLeague: LeaderboardResultLeague,
    val user: LeaderboardResultUser,
    val zone: LeaderboardZone
) : Parcelable
