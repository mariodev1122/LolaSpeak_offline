package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants

data class FirstLaunchResponse(
    val reviews: List<OnboardingReview>,
    val topics: List<Topic>
)
