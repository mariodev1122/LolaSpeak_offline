package com.lolaspeak.lolaspeak.networking.model.common

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class AlignedTextItem(
    val end: Float,
    val start: Float,
    val word: String
) : Parcelable
