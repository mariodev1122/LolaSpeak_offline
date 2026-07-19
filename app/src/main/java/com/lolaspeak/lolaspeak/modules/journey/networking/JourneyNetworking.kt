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

    override suspend fun checkCourseIsCompleted(courseId: Int): CourseCompletedInfo? {
        return (try {
            apiService.checkCourseIsCompleted(courseId)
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
            JourneyFlowData(useBothFlows = true, currentFlow = JourneyFlowType.UNDEFINED)
        }
    }

    override suspend fun getJourneysNewFlow(sectionId: Int): JourneyResponseV4? {
        return (try {
            apiService.getJourneysV4(sectionId)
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

    override suspend fun saveJourneyV3ItemProgress(itemId: Int, includeTips: Boolean): OkResponse? {
        return (try {
            apiService.saveJourneyV3ItemProgress(JourneyItemProgressRequest(includeTips = includeTips, itemId = itemId))
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveJourneyWordsState(itemId: Int, request: JourneyWordsProgressRequest): OkResponse? {
        return (try {
            apiService.saveJourneyWordsState(itemId, request)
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
