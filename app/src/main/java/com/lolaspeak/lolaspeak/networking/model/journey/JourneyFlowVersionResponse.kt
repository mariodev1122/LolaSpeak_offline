package com.lolaspeak.lolaspeak.networking.model.journey

import com.google.gson.annotations.SerializedName

data class JourneyFlowVersionResponse(
    @SerializedName("use_both_flow")
    val useBothFlows: Boolean,
    @SerializedName("current_flow")
    val currentFlow: String?
)
