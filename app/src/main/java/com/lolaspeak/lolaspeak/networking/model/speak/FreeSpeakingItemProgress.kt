package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class FreeSpeakingItemProgress(
    @SerializedName("goals_passed")
    val goalsPassed: Int,
    @SerializedName("quality_avg")
    val quality: Float,
    val completed: Boolean,
    @SerializedName("avg_cefr")
    val averageLevel: String?,
    @SerializedName("nativeness_percent")
    val nativeness: Float?
)
