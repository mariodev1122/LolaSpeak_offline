package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class FreeSpeakingByTopicsResponse(
    @SerializedName("free_speaking")
    val freeSpeaking: FreeSpeakingData,
    val categories: List<FreeSpeakingCategory>
)
