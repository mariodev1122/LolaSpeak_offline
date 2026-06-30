package com.lolaspeak.lolaspeak.networking.model.practice

import com.google.gson.annotations.SerializedName

data class EpisodeProgressRequest(
    @SerializedName("episode")
    val episodeID: Int,
    @SerializedName("training_quality")
    val trainingQuality: Float? = null,
    @SerializedName("oscar_quality")
    val oscarQuality: Float? = null,
    @SerializedName("segments_progress")
    val segmentProgressList: List<SegmentProgress>? = null,
    @SerializedName("journey_unit")
    val journeyUnitId: Int? = null,
)
