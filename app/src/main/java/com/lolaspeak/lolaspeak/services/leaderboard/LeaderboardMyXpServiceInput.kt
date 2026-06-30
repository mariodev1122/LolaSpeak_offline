package com.lolaspeak.lolaspeak.services.leaderboard

import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData

interface LeaderboardMyXpServiceInput {

    var myXpData: LeaderboardMyXpData?
    suspend fun checkXpChange(): Any
}
