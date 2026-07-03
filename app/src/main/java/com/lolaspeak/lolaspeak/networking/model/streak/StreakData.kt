package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class StreakData(
    val date: String,
    @SerializedName("is_freeze")
    val isFreeze: Boolean,
    val state: String
) : Parcelable
