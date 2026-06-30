package com.lolaspeak.lolaspeak.services.analytics.internal

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

interface InternalAnalyticsInput {

    suspend fun eventFirstLaunch(): InternalAnalytics.FirstLaunchEventResult?

    suspend fun setInstanceId(instanceId: String?)

    suspend fun eventNotificationEnabled(enabled: Boolean)

    suspend fun eventLanguage(language: String)

    suspend fun eventUsersLevel(level: EnglishLevel)

    suspend fun eventOnboardingFinished()

    suspend fun eventJourneysItemFinished(kind: String)

    suspend fun eventTipFinished()

    suspend fun eventEpisodeFinished(quality: Float)

    suspend fun eventWatchVideoFinished()

    suspend fun eventPhraseFinished(quality: Float)

    suspend fun eventChatFinished(quality: Float)

    suspend fun getTokenForUserIdChanging(): String?

    suspend fun changeUserId(token: String)

    suspend fun experimentAndroidPaywallMar16(isNew: Boolean)

    suspend fun eventOnboardingFlowFinished(
        onboardingFlowTime: Long,
        topicsCount: Int,
        strugglesCount: Int,
        strugglesVideosCount: Int,
        name: String,
        how: List<Int>,
        why: List<Int>,
    )

    suspend fun eventSubscriptionSuccessful(
        paywallTime: Long,
        paywallActivitiesCount: Int,
        paywallSource: String,
    )

    suspend fun eventCancelSubscriptionView(step: Int)
}
