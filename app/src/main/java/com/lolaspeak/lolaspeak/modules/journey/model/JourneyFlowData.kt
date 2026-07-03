package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse

data class JourneyFlowData(
    val currentFlow: JourneyFlowType,
    val useBothFlows: Boolean
)
