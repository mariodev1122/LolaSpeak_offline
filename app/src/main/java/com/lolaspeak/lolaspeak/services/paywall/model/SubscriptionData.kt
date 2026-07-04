package com.lolaspeak.lolaspeak.services.paywall.model


data class SubscriptionData(
    val isSubscribed: Boolean,
    val subscriptionSource: SubscriptionSource
) {
    constructor() : this(isSubscribed = false, subscriptionSource = SubscriptionSource.UNDEFINED)
}
