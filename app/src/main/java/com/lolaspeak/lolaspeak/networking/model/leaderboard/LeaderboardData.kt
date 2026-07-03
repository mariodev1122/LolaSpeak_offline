package com.lolaspeak.lolaspeak.networking.model.leaderboard


data class LeaderboardData(
    val leagues: List<LeaderboardLeague>,
    val users: List<LeaderboardUser>
)
