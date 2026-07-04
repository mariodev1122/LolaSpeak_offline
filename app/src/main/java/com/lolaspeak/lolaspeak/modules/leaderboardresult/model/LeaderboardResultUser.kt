package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultUser as NetworkLeaderboardResultUser
import kotlinx.parcelize.Parcelize

@Parcelize
data class LeaderboardResultUser(
    val avatar: String,
    val username: String
) : Parcelable {
    constructor(model: NetworkLeaderboardResultUser) : this(
        avatar = model.avatar.orEmpty(),
        username = model.username.orEmpty(),
    )
}
