package com.lolaspeak.lolaspeak.networking.model.recent

import com.facebook.appevents.iap.InAppPurchaseConstants

data class RecentPeriod(
    val data: List<RecentItem>,
    val type: String
)
