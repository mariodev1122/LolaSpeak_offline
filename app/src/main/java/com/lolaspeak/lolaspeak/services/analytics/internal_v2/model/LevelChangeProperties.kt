package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class LevelChangeProperties(
    @SerializedName("user_level")
    val userLevel: String
)
