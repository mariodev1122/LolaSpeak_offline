package com.lolaspeak.lolaspeak.modules.journey.model

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class NewJourneyItemFeedback(
    val currentGlobalPosition: Int,
    val episodeTips: Boolean,
    val itemId: Int,
    val rate: Int,
    val unitId: Int
) : Parcelable
