package com.lolaspeak.lolaspeak.modules.achievement.model

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class AchievementItem(
    val courseId: Int,
    val kind: AchievementKind,
    val level: Int,
    val state: AchievementState,
    val totalAmount: Int
) : Parcelable
