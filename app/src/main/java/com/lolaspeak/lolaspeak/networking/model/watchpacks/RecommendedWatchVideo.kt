package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.google.gson.annotations.SerializedName

data class RecommendedWatchVideo(
    val available: Boolean,
    @SerializedName("recommend_cover_image")
    val coverImage: String?,
    @SerializedName("cover_video")
    var coverVideo: String?,
    val id: Int,
    val name: String,
    val pack: RecommendedWatchPack?,
    val viewed: Boolean
)
