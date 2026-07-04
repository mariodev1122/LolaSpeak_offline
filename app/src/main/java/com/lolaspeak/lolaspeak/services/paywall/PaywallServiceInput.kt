package com.lolaspeak.lolaspeak.services.paywall

import android.app.Activity
import com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
import com.revenuecat.purchases.Package
import java.text.NumberFormat

interface PaywallServiceInput {

    fun getCountryCode(): String
    fun getCurrentPaywallInfo(): PaywallInfo?
    suspend fun cancelPersonalOffer()
    suspend fun fetchCurrentPaywallInfo()
    fun getPriceFormatter(currentLanguage: String): NumberFormat
    suspend fun getSubscriptionData(): SubscriptionData
    suspend fun notifyWasSubscribed(): Boolean
    suspend fun purchaseConsumable(activity: Activity, aPackage: Package): ConsumablePurchaseResult
    suspend fun purchaseSubscription(
        activity: Activity,
        aPackage: Package,
        notificationRequired: Boolean,
        paywallSessionId: String,
    ): SubscriptionPurchaseResult
    suspend fun startWinbackTimer()
}
