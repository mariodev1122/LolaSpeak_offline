package com.lolaspeak.lolaspeak.networking.model.episodetips

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class TipsData(
    val episodeName: String? = null,
    @SerializedName("next_video")
    val nextVideo: TipsNextVideo? = null,
    val tips: List<TipData>,
) : Parcelable
