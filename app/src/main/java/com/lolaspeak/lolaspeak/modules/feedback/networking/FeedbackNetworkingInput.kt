package com.lolaspeak.lolaspeak.modules.feedback.networking

import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData

interface FeedbackNetworkingInput {

    suspend fun sendChatFeedback(data: ChatFeedbackRequestData)
    suspend fun sendCourseFeedback(data: CourseFeedbackRequestData)
    suspend fun sendEmail(data: UsersEmailRequestData)
    suspend fun sendEpisodeFeedback(data: EpisodeFeedbackRequestData)
    suspend fun sendIssue(data: IssueRequestData)
    suspend fun sendNewJourneyItemFeedback(data: NewJourneyItemFeedbackRequestData)
}
