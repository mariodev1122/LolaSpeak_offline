package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.google.gson.annotations.SerializedName

data class LeaderboardResponse(
    val assigned: Boolean,
    val data: LeaderboardData,
    @SerializedName("end_timestamp")
    val endTimestamp: Long
)
