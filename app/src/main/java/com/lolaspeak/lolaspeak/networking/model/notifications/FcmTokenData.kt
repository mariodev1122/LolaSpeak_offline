package com.lolaspeak.lolaspeak.networking.model.notifications

data class FcmTokenData(
    val token: String,
    val device: String = "ANDROID",
)
