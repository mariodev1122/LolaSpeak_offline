package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class StreakData(
    val date: String,
    val state: String,
    @SerializedName("is_freeze")
    val isFreeze: Boolean = false,
) : Parcelable
