package com.lolaspeak.lolaspeak.modules.journey.networking

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo

interface JourneyNetworkingInput {

    suspend fun checkCourseIsCompleted(courseId: Int): CourseCompletedInfo?
    suspend fun checkJourneyUpdates(unitId: Int, type: String, state: String): JourneyUpdates?
    suspend fun getJourneyFlowVersion(): JourneyFlowData?
    suspend fun getJourneysNewFlow(sectionId: Int): JourneyResponseV4?
    suspend fun getJourneysNewFlow(): JourneyResponseV4?
    suspend fun getJourneysOldFlow(): JourneyResponse?
    suspend fun saveJourneyItemType(data: JourneyItemTypeData): OkResponse?
    suspend fun saveJourneyV3ItemProgress(itemId: Int, includeTips: Boolean): OkResponse?
    suspend fun saveJourneyWordsState(itemId: Int, request: JourneyWordsProgressRequest): OkResponse?
    suspend fun sendJourneyItemFeedback(request: JourneyItemFeedbackRequestData)
    suspend fun sendNewJourneyItemFeedback(request: NewJourneyItemFeedbackRequestData)
    suspend fun startStreakChallenge(): OkResponse?
}
