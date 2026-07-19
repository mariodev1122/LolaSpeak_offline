package com.lolaspeak.lolaspeak.networking.model.purchases

import com.google.gson.annotations.SerializedName

data class PersonalOffersData(
    @SerializedName("is_subscribed")
    val isSubscribed: Boolean,
    val state: String?,
    @SerializedName("expiration_at")
    val expirationAt: Long?,
    @SerializedName("subscription_source")
    val subscriptionSource: String?
)
