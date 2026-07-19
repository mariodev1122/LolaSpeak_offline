package com.lolaspeak.lolaspeak.networking.model.episodes

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Benefit(
    val id: Int,
    val image: String?,
    val description: String
) : Parcelable
