package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class StreakProgress(
    @SerializedName("last_week")
    val lastWeek: List<StreakData>,
    @SerializedName("current_streaks_count")
    val currentStreaksCount: Int,
    @SerializedName("challenge_streaks_progress")
    val challengeStreaksProgress: Int,
    @SerializedName("challenge_streaks_days")
    val challengeStreaksDays: List<Int>,
    @SerializedName("reached_goal")
    val reachedGoal: StreaksReachedGoal?,
) : Parcelable
