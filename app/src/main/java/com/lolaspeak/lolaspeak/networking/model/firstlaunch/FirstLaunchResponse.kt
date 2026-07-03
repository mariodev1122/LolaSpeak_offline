package com.lolaspeak.lolaspeak.networking.model.firstlaunch


data class FirstLaunchResponse(
    val reviews: List<OnboardingReview>,
    val topics: List<Topic>
)
