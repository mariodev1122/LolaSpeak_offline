package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class LeaderboardResultUser(
    val avatar: String,
    val username: String
) : Parcelable
