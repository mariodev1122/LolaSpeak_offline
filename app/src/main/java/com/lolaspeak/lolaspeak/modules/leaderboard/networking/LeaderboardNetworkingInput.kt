package com.lolaspeak.lolaspeak.modules.leaderboard.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse

interface LeaderboardNetworkingInput {

    suspend fun checkLeaderboardResult(): LeaderboardResultResponse?
    suspend fun generateLeaderboardAvatar(): LeaderboardAvatarResponse?
    suspend fun generateLeaderboardUsername(): LeaderboardUsernameResponse?
    suspend fun getLeaderboard(): LeaderboardResponse?
    suspend fun getLeaderboardMyXp(): LeaderboardMyXpResponse?
    suspend fun notifyLeaderboardResultSeen(): OkResponse?
    suspend fun saveLeaderboardAvatar(avatarUrl: String): OkResponse?
    suspend fun saveLeaderboardUsername(userName: String): OkResponse?
    suspend fun startLeaderboardCompetition(): OkResponse?
}
