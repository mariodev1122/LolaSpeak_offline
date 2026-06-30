package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class RequestBody(
    val event: String,
    val properties: Any,
    @SerializedName("application_info")
    val applicationInfo: ApplicationInfo,
    @SerializedName("device_info")
    val deviceInfo: DeviceInfo,
    @SerializedName("user_info")
    val userInfo: UserInfo,
    @SerializedName("session_id")
    val sessionId: String,
)
