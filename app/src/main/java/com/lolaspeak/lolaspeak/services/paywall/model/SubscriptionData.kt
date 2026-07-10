package com.lolaspeak.lolaspeak.services.paywall.model


data class SubscriptionData(
    val isSubscribed: Boolean = false,
    val subscriptionSource: SubscriptionSource = SubscriptionSource.UNDEFINED
)
