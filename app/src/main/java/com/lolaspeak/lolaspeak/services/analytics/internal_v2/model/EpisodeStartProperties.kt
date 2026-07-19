package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class EpisodeStartProperties(
    val id: Int,
    val mode: EpisodeStartMode,
    @SerializedName("practice_session_id")
    val practiceSessionId: String,
    @SerializedName("from_journey")
    val fromJourney: Boolean
)
