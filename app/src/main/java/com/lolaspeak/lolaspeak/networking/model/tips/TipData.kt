package com.lolaspeak.lolaspeak.networking.model.tips

import android.os.Parcelable
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import kotlinx.parcelize.Parcelize

@Parcelize
data class TipData(
    val duration: Float,
    val id: Int,
    val name: String,
    val timeline: List<SegmentData>,
    val video: String?
) : Parcelable
