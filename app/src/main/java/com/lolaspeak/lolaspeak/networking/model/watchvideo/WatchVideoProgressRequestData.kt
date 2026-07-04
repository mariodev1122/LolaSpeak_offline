package com.lolaspeak.lolaspeak.networking.model.watchvideo

import com.google.gson.annotations.SerializedName

data class WatchVideoProgressRequestData(
    val completed: Boolean,
    @SerializedName("journey_unit")
    val journeyUnitId: Int?,
    val source: String,
    @SerializedName("watch_video")
    val videoId: Int
)
