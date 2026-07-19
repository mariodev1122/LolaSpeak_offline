package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class FreeSpeakingChatCloseProperties(
    @SerializedName("practice_session_id")
    val practiceSessionId: String,
    @SerializedName("completion_rate")
    val completionRate: Float
)
