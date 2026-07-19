package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class ApplicationInfo(
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("app_build_number")
    val appBuildNumber: String
)
