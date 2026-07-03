package com.lolaspeak.lolaspeak.networking.model.progress

import com.google.gson.annotations.SerializedName

data class EpisodesCompletedCountData(
    @SerializedName("episodes_completed")
    val episodesCompleted: Int
)
