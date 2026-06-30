package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants

data class FreeSpeakingData(
    val available: Boolean,
    val data: List<FreeSpeakingTopicItem>
)
