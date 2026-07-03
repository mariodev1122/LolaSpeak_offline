package com.lolaspeak.lolaspeak.modules.universalfeedback.model

data class UserComplaintReasonItem(
    val reason: UserComplaintReason,
    var selected: Boolean = false,
)
