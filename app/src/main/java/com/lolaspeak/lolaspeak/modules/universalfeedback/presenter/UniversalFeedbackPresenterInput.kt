package com.lolaspeak.lolaspeak.modules.universalfeedback.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface UniversalFeedbackPresenterInput {

    fun close(): Unit
    fun presentActivityResult(): Unit
    fun presentContinueButtonState(enabled: Boolean): Unit
    fun presentNoComplaintReasons(): Unit
    fun presentUserComplaintReasons(reasons: List<UserComplaintReasonItem>): Unit
}
