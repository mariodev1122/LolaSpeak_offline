package com.lolaspeak.lolaspeak.networking.model.achievements

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

data class AchievementsProgressData(
    val completed: List<AchievementsProgressDataItem>,
    @SerializedName("current_streak")
    val currentStreak: StreakProgress?,
    @SerializedName("in_progress")
    val inProgress: List<AchievementsProgressDataItem>
)
