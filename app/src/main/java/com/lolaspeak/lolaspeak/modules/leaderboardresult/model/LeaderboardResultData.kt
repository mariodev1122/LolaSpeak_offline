package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.mixpanel.android.util.MPConstants
import io.sentry.SentryBaseEvent
import kotlinx.parcelize.Parcelize

@Parcelize
data class LeaderboardResultData(
    val lowerLeague: LeaderboardResultLeague,
    val newLeague: LeaderboardResultLeague,
    val position: Int,
    val upperLeague: LeaderboardResultLeague,
    val user: LeaderboardResultUser,
    val zone: LeaderboardZone
) : Parcelable
