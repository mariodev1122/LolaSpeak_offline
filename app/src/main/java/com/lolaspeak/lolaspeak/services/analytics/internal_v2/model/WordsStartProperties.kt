package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class WordsStartProperties(
    val source: WordsStartSource,
    @SerializedName("practice_session_id")
    val practiceSessionId: String,
    @SerializedName("topic_id")
    val topicId: Int
)
