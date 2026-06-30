package com.lolaspeak.lolaspeak.modules.paywall.model

enum class PaywallType {
    FREE_TRIAL,
    SPECIAL_OFFER,
    BEST_OFFER,
    WINBACK_OFFER,
    NONE;

    val analyticsName: String
        get() = when (this) {
            FREE_TRIAL -> "TRIAL"
            SPECIAL_OFFER -> "SPECIAL"
            BEST_OFFER -> "BEST"
            WINBACK_OFFER -> "WINBACK"
            NONE -> "NONE"
        }
}
