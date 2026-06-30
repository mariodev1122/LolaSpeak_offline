package com.lolaspeak.lolaspeak.networking.model.pronunciation

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class PronunciationProb(
    val prob: Double,
    val symb: String
) : Parcelable
