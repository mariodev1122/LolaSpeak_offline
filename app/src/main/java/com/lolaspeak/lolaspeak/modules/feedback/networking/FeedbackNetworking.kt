package com.lolaspeak.lolaspeak.modules.feedback.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData

class FeedbackNetworking(
    private val apiService: NetworkApiService,
) : FeedbackNetworkingInput {

    override suspend fun sendChatFeedback(data: ChatFeedbackRequestData) {
        try {
            apiService.sendChatFeedback(data)
        } catch (e: Exception) {
        }
    }

    override suspend fun sendCourseFeedback(data: CourseFeedbackRequestData) {
        try {
            apiService.sendCourseFeedback(data)
        } catch (e: Exception) {
        }
    }

    override suspend fun sendEmail(data: UsersEmailRequestData) {
        try {
            apiService.sendEmail(data)
        } catch (e: Exception) {
        }
    }

    override suspend fun sendEpisodeFeedback(data: EpisodeFeedbackRequestData) {
        try {
            apiService.sendEpisodeFeedback(data)
        } catch (e: Exception) {
        }
    }

    override suspend fun sendIssue(data: IssueRequestData) {
        try {
            apiService.sendIssue(data)
        } catch (e: Exception) {
        }
    }

    override suspend fun sendNewJourneyItemFeedback(data: NewJourneyItemFeedbackRequestData) {
        try {
            apiService.sendNewJourneyItemFeedback(data)
        } catch (e: Exception) {
        }
    }
}
