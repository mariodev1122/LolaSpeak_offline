package com.lolaspeak.lolaspeak.services.paywall.model


data class ConsumablePurchaseResult(
    val orderId: String,
    val success: Boolean,
    val userCancelled: Boolean
)
