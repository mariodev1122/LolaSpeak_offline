package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.google.gson.annotations.SerializedName

data class LeaderboardMyXpData(
    val avatar: String?,
    val league: LeaderboardLeague,
    @SerializedName("user_position")
    val userPosition: Int,
    @SerializedName("user_xp")
    val userXp: Int,
    val username: String?,
    val zone: String
)
