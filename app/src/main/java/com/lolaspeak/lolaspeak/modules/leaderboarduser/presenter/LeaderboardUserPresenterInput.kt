package com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter

interface LeaderboardUserPresenterInput {

    fun close(): Unit
    fun presentAvatar(avatarUrl: String): Unit
    fun presentEditMode(): Unit
    fun presentGenerateScreen(): Unit
    fun presentInvitationScreen(): Unit
    fun presentLeaderboardScreen(): Unit
    fun presentOnboardingMode(): Unit
    fun presentUsername(username: String): Unit
}
