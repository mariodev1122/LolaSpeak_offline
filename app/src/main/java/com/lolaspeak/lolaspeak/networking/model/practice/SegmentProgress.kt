package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class SegmentProgress(
    @SerializedName("segment_id")
    val segmentId: Int,
    var file: String? = null,
    @SerializedName("recognized_text")
    var recognizedText: String = "",
    val quality: Float = 0f,
) : Parcelable
