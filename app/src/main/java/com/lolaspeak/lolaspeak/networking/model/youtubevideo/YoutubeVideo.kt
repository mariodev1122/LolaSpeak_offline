package com.lolaspeak.lolaspeak.networking.model.youtubevideo

import com.google.gson.annotations.SerializedName

data class YoutubeVideo(
    val image: String?,
    val position: Int,
    @SerializedName("video_id")
    val videoId: String
)
