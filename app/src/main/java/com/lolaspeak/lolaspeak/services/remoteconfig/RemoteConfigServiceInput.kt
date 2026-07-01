package com.lolaspeak.lolaspeak.services.remoteconfig

import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.GuidedSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.OnboardingSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationModelSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings

interface RemoteConfigServiceInput {

    val paywallCongratulationUrl: String

    suspend fun fetch()

    fun getUpdateStatus(): UpdateStatus
    fun getRecentMaxCount(): Long
    fun getAbTest19(): Boolean
    fun getPronunciationSettings(): PronunciationSettings
    fun getOnboardingSettings(): OnboardingSettings
    fun getPronunciationModelSettings(): PronunciationModelSettings
    fun getVideoPracticeWizardSpeedSettings(): VideoPracticeWizardSpeedSettings
    fun getAndroidPronunciationServers(): List<String>
    fun getGuidedSpeakingConfig(): GuidedSpeakingConfig
    fun getStudyBuddyConfig(): StudyBuddyConfig
    fun getFreeSpeakingConfig(): FreeSpeakingConfig
    fun showLongSubscribeButtonText(): Boolean
    fun studyBuddyCollaborativeFiltering(): Boolean
    fun getReviewAccounts(): List<ReviewAccount>
    fun featureFamilyPlanIsEnabled(): Boolean
    fun getInactiveEvents(): List<String>
    fun androidRecognitionTestEnabled(): Boolean
    fun isMixpanelEnabled(): Boolean
}
