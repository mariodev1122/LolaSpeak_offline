package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class FreeSpeakingByTopicsResponse(
    val categories: List<FreeSpeakingCategory>,
    @SerializedName("free_speaking")
    val freeSpeaking: FreeSpeakingData
)
