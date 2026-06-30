package com.lolaspeak.lolaspeak.services.paywall.model

enum class SubscriptionSource {
    REVENUECAT,
    STRIPE,
    FAMILY_ATTACHMENT,
    PROMO,
    UNDEFINED;

    companion object {
        fun parse(value: String?): SubscriptionSource = when (value) {
            "REVENUECAT" -> REVENUECAT
            "STRIPE" -> STRIPE
            "FAMILY_ATTACHMENT" -> FAMILY_ATTACHMENT
            "PROMO" -> PROMO
            else -> UNDEFINED
        }
    }
}
