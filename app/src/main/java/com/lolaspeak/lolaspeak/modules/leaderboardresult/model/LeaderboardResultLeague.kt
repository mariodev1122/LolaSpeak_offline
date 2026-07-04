package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague
import kotlinx.parcelize.Parcelize

@Parcelize
data class LeaderboardResultLeague(
    val image: String,
    val name: String
) : Parcelable {
    constructor(model: LeaderboardLeague) : this(
        name = model.name,
        image = model.image.orEmpty(),
    )
}
