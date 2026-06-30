package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class TopicsRequest(
    @SerializedName("favorite_topics")
    val favoriteTopics: List<Integer>
)
