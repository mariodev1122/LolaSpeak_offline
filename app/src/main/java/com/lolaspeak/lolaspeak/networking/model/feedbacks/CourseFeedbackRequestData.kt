package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.google.gson.annotations.SerializedName

data class CourseFeedbackRequestData(
    @SerializedName("course")
    val courseId: Int,
    val text: String?,
    val rate: Int?
)
