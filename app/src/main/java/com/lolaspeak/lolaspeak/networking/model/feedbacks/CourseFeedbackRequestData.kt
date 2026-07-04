package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class CourseFeedbackRequestData(
    @SerializedName("course")
    val courseId: Int,
    val rate: Int?,
    val text: String?
)
