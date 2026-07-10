package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class PronunciationStartProperties(
    @SerializedName("episode_id")
    val episodeId: Int?,
    @SerializedName("from_journey")
    val fromJourney: Boolean,
    @SerializedName("phrase_pack_id")
    val phrasePackId: Int?,
    @SerializedName("practice_session_id")
    val practiceSessionId: String
)
