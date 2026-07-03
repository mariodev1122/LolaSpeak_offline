package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class NotificationRequest(
    @SerializedName("notification_enabled")
    val notificationEnabled: Boolean,
    @SerializedName("notification_time")
    val notificationTime: String
)
