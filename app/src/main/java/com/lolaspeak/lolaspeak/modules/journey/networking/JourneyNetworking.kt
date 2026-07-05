package com.lolaspeak.lolaspeak.modules.journey.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo

class JourneyNetworking(
    private val apiService: NetworkApiService,
) : JourneyNetworkingInput {

    override suspend fun checkCourseIsCompleted(i: Int): CourseCompletedInfo? {
        return (try {
            apiService.checkCourseIsCompleted(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun checkJourneyUpdates(unitId: Int, type: String, state: String): JourneyUpdates? {
        return (try {
            apiService.checkJourneyUpdates(unitId, type, state)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getJourneyFlowVersion(): JourneyFlowData? {
        return try {
            val response = apiService.getJourneyFlowVersion()
            JourneyFlowData.parse(response)
        } catch (_: Exception) {
            JourneyFlowData(JourneyFlowType.UNDEFINED, useBothFlows = true)
        }
    }

    override suspend fun getJourneysNewFlow(i: Int): JourneyResponseV4? {
        return (try {
            apiService.getJourneysV4(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getJourneysNewFlow(): JourneyResponseV4? {
        return (try {
            apiService.getJourneysV4()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getJourneysOldFlow(): JourneyResponse? {
        return (try {
            apiService.getJourneysV2()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveJourneyItemType(data: JourneyItemTypeData): OkResponse? {
        return (try {
            apiService.saveJourneyItemType(data)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveJourneyV3ItemProgress(i: Int, z: Boolean): OkResponse? {
        return (try {
            apiService.saveJourneyV3ItemProgress(JourneyItemProgressRequest(includeTips = z, itemId = i))
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveJourneyWordsState(i: Int, request: JourneyWordsProgressRequest): OkResponse? {
        return (try {
            apiService.saveJourneyWordsState(i, request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun sendJourneyItemFeedback(request: JourneyItemFeedbackRequestData) {
        try {
            apiService.sendJourneyItemFeedback(request)
        } catch (e: Exception) {
        }
    }

    override suspend fun sendNewJourneyItemFeedback(request: NewJourneyItemFeedbackRequestData) {
        try {
            apiService.sendNewJourneyItemFeedback(request)
        } catch (e: Exception) {
        }
    }

    override suspend fun startStreakChallenge(): OkResponse? {
        return (try {
            apiService.startStreakChallenge()
        } catch (e: Exception) {
            null
        })
    }
}
