package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import io.sentry.protocol.User
import kotlinx.parcelize.Parcelize

@Parcelize
data class LeaderboardResultUser(
    val avatar: String,
    val username: String
) : Parcelable
