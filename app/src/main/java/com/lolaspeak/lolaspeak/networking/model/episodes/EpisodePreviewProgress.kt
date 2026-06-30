package com.lolaspeak.lolaspeak.networking.model.episodes

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class EpisodePreviewProgress(
    @SerializedName("oscar_quality")
    val oscarQuality: Float?,
    @SerializedName("pronunciation_quality")
    val pronunciationQuality: Float?,
    @SerializedName("tips_passed")
    val tipsPassed: Int,
    @SerializedName("training_quality")
    val trainingQuality: Float?
) : Parcelable
