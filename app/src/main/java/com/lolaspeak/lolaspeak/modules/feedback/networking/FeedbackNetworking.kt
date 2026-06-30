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

    override suspend fun sendChatFeedback(chatFeedbackRequestData: ChatFeedbackRequestData): Any {
        return (try {
            apiService.sendChatFeedback(chatFeedbackRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun sendCourseFeedback(courseFeedbackRequestData: CourseFeedbackRequestData): Any {
        return (try {
            apiService.sendCourseFeedback(courseFeedbackRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun sendEmail(usersEmailRequestData: UsersEmailRequestData): Any {
        return (try {
            apiService.sendEmail(usersEmailRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun sendEpisodeFeedback(episodeFeedbackRequestData: EpisodeFeedbackRequestData): Any {
        return (try {
            apiService.sendEpisodeFeedback(episodeFeedbackRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun sendIssue(issueRequestData: IssueRequestData): Any {
        return (try {
            apiService.sendIssue(issueRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun sendNewJourneyItemFeedback(
        newJourneyItemFeedbackRequestData: NewJourneyItemFeedbackRequestData,
    ): Any {
        return (try {
            apiService.sendNewJourneyItemFeedback(newJourneyItemFeedbackRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }
}
