package com.lolaspeak.lolaspeak.modules.universalfeedback.networking

import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData

interface UniversalFeedbackNetworkingInput {

    suspend fun sendFeedback(data: UniversalFeedbackRequestData)
}
