package com.lolaspeak.lolaspeak.modules.journey.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData

class JourneyNetworking(
    private val apiService: NetworkApiService,
) : JourneyNetworkingInput {

    override suspend fun checkCourseIsCompleted(i: Int): Any {
        return (try {
            apiService.checkCourseIsCompleted(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun checkJourneyUpdates(i: Int, str: String, str2: String): Any {
        return (try {
            apiService.checkJourneyUpdates(i, str, str2)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getJourneyFlowVersion(): Any {
        return try {
            val response = apiService.getJourneyFlowVersion()
            parseJourneyFlow(response)
        } catch (_: Exception) {
            JourneyFlowData(JourneyFlowType.UNDEFINED, useBothFlows = true)
        } as Any
    }

    override suspend fun getJourneysNewFlow(i: Int): Any {
        return (try {
            apiService.getJourneysV4(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getJourneysNewFlow(): Any {
        return (try {
            apiService.getJourneysV4()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getJourneysOldFlow(): Any {
        return (try {
            apiService.getJourneysV2()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveJourneyItemType(journeyItemTypeData: JourneyItemTypeData): Any {
        return (try {
            apiService.saveJourneyItemType(journeyItemTypeData)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveJourneyV3ItemProgress(i: Int, z: Boolean): Any {
        return (try {
            apiService.saveJourneyV3ItemProgress(JourneyItemProgressRequest(includeTips = z, itemId = i))
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveJourneyWordsState(i: Int, journeyWordsProgressRequest: JourneyWordsProgressRequest): Any {
        return (try {
            apiService.saveJourneyWordsState(i, journeyWordsProgressRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun sendJourneyItemFeedback(journeyItemFeedbackRequestData: JourneyItemFeedbackRequestData): Any {
        return (try {
            apiService.sendJourneyItemFeedback(journeyItemFeedbackRequestData)
            Unit
        } catch (e: Exception) {
            Unit
        }) as Any
    }

    override suspend fun sendNewJourneyItemFeedback(newJourneyItemFeedbackRequestData: NewJourneyItemFeedbackRequestData): Any {
        return (try {
            apiService.sendNewJourneyItemFeedback(newJourneyItemFeedbackRequestData)
            Unit
        } catch (e: Exception) {
            Unit
        }) as Any
    }

    override suspend fun startStreakChallenge(): Any {
        return (try {
            apiService.startStreakChallenge()
        } catch (e: Exception) {
            null
        }) as Any
    }

    private fun parseJourneyFlow(response: JourneyFlowVersionResponse): JourneyFlowData {
        val flowType = when (response.currentFlow.lowercase()) {
            "v2" -> JourneyFlowType.V2
            "v3" -> JourneyFlowType.V3
            else -> JourneyFlowType.UNDEFINED
        }
        return JourneyFlowData(flowType, response.useBothFlows)
    }
}
