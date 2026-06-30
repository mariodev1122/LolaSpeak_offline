package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.google.gson.annotations.SerializedName

data class LeaderboardUser(
    @SerializedName("user_id")
    val userId: Int,
    val avatar: String?,
    val username: String?,
    val xp: Int,
    val zone: String,
    val me: Boolean,
    @SerializedName("user_position")
    val userPosition: Int,
)
