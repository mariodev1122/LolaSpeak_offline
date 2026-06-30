package com.lolaspeak.lolaspeak.modules.achievement.model

import android.os.Parcelable
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressDataItem
import kotlinx.parcelize.Parcelize
import kotlin.math.min

@Parcelize
data class AchievementItem(
    val kind: AchievementKind = AchievementKind.LORD_OF_TIME,
    val state: AchievementState = AchievementState.LOCKED,
    var image: String = "",
    var bigImage: String = "",
    var shareImage: String = "",
    var currentAmount: Int = 0,
    var completedAmount: Int = 0,
    var inProgressAmount: Int = 0,
    val totalAmount: Int = 0,
    val level: Int = 0,
    val courseId: Int = 0,
    var isSeeMoreItem: Boolean = false,
) : Parcelable {

    val progress: Float
        get() = if (totalAmount == 0) 0f else currentAmount.toFloat() / totalAmount

    val completedFraction: Float
        get() = if (totalAmount == 0) 0f else min(completedAmount.toFloat() / totalAmount, 1f)

    val inProgressFraction: Float
        get() = if (totalAmount == 0) 0f else min(inProgressAmount.toFloat() / totalAmount, 1f)

    constructor(model: AchievementsProgressDataItem) : this(
        kind = AchievementKind.fromDbName(model.type),
        state = AchievementState.COMPLETED,
        image = model.image,
        bigImage = model.image,
        shareImage = model.shareImage,
        currentAmount = model.progress,
        completedAmount = model.progress,
        inProgressAmount = 0,
        totalAmount = model.amount,
        level = model.level,
        courseId = 0,
        isSeeMoreItem = false,
    )
}
