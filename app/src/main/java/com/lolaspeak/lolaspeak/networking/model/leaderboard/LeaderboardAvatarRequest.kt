package com.lolaspeak.lolaspeak.networking.model.leaderboard

import com.google.gson.annotations.SerializedName

data class LeaderboardAvatarRequest(
    @SerializedName("avatar_url")
    val avatarUrl: String
)
