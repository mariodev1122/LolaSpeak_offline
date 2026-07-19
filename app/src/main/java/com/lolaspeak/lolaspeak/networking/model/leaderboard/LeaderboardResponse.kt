package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.google.gson.annotations.SerializedName

data class LeaderboardResponse(
    @SerializedName("end_timestamp")
    val endTimestamp: Long,
    val assigned: Boolean,
    val data: LeaderboardData
)
