package com.lolaspeak.lolaspeak.networking.model.watchvideo

import com.google.gson.annotations.SerializedName

data class WatchVideoProgressRequestData(
    @SerializedName("watch_video")
    val videoId: Int,
    val completed: Boolean,
    val source: String,
    @SerializedName("journey_unit")
    val journeyUnitId: Int?
)
