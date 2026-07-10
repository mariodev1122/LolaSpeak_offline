package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class PracticeRateProperties(
    @SerializedName("journey_item_id")
    val journeyItemId: Int,
    @SerializedName("journey_practice_type")
    val journeyPracticeType: String,
    val rate: Int,
    val source: PracticeRateSource
)
