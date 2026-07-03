package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse

data class JourneyFlowData(
    val currentFlow: JourneyFlowType,
    val useBothFlows: Boolean
) {

    companion object {

        fun parse(model: JourneyFlowVersionResponse): JourneyFlowData {
            val journeyFlowType = when (model.currentFlow) {
                "v2" -> JourneyFlowType.V2
                "v3" -> JourneyFlowType.V3
                else -> JourneyFlowType.UNDEFINED
            }

            return JourneyFlowData(
                useBothFlows = model.useBothFlows,
                currentFlow = journeyFlowType
            )
        }
    }
}