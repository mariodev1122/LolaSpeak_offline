package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class TipsOpenProperties(
    @SerializedName("episode_id")
    val episodeId: Int?,
    @SerializedName("from_journey")
    val fromJourney: Boolean,
    val ids: List<Int>,
    @SerializedName("practice_session_id")
    val practiceSessionId: String
)
