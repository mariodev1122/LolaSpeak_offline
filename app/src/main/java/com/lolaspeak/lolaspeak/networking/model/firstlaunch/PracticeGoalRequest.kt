package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class PracticeGoalRequest(
    @SerializedName("practice_goal")
    val practiceGoal: String
)
