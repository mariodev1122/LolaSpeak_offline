package com.lolaspeak.lolaspeak.modules.leaderboard.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarRequest
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameRequest

class LeaderboardNetworking(
    private val apiService: NetworkApiService,
) : LeaderboardNetworkingInput {

    override suspend fun checkLeaderboardResult(): Any {
        return (try {
            apiService.checkLeaderboardResult()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun generateLeaderboardAvatar(): Any {
        return (try {
            apiService.generateLeaderboardAvatar()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun generateLeaderboardUsername(): Any {
        return (try {
            apiService.generateLeaderboardUsername()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getLeaderboard(): Any {
        return (try {
            apiService.getLeaderboard()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getLeaderboardMyXp(): LeaderboardMyXpResponse? {
        return (try {
            apiService.getLeaderboardMyXp()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun notifyLeaderboardResultSeen(): Any {
        return (try {
            apiService.notifyLeaderboardResultSeen()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveLeaderboardAvatar(str: String): Any {
        return (try {
            apiService.saveLeaderboardAvatar(LeaderboardAvatarRequest(str))
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveLeaderboardUsername(str: String): Any {
        return (try {
            apiService.saveLeaderboardUsername(LeaderboardUsernameRequest(str))
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun startLeaderboardCompetition(): Any {
        return (try {
            apiService.startLeaderboardCompetition()
        } catch (e: Exception) {
            null
        }) as Any
    }
}
