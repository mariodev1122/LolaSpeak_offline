package com.lolaspeak.lolaspeak.networking.model.episodeinfo

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class EpisodeInfoData(
    @SerializedName("course_id")
    val courseId: Int,
    @SerializedName("course_title")
    val courseTitle: String,
    val id: Int,
    val name: String,
    val progress: EpisodeInfoProgress?,
    @SerializedName("tips_count")
    val tipsCount: Int
) : Parcelable
