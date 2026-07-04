package com.lolaspeak.lolaspeak.networking.model.purchases

import com.google.gson.annotations.SerializedName

data class SubscriptionInfoData(
    @SerializedName("is_subscribed")
    val isSubscribed: Boolean,
    @SerializedName("subscription_source")
    val subscriptionSource: String?
)
