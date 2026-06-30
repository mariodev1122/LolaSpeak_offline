package com.lolaspeak.lolaspeak.modules.settings.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime

interface SettingsPresenterInput {

    fun close()
    fun disableNotification()
    fun presentAuthorizedUser(userEmail: String)
    fun presentButtonLoader(loading: Boolean)
    fun presentCancelSubscription()
    fun presentChangeLanguageScreen()
    fun presentDailyWordsWidgetModal()
    fun presentEnglishLevelActivity(currentEnglishLevel: EnglishLevel)
    fun presentFamilyPlanListScreen()
    fun presentFaqList()
    fun presentGiftActivationScreen()
    fun presentGiftPurchaseList()
    fun presentGiftPurchaseScreen()
    fun presentIssueReportModal()
    fun presentJourneySettingsActivity()
    fun presentLanguagesScreen(screenType: LanguagesScreenType)
    fun presentLoaderState(showLoader: Boolean)
    fun presentMainActivity(fromLogout: Boolean)
    fun presentMenu(
        menuType: SettingsMenuType,
        isAuthorized: Boolean,
        email: String?,
        notificationIsEnabled: Boolean,
        dailyNotificationTime: DailyNotificationTime,
        versionName: String,
        versionCode: Int,
        userID: String,
        isSubscribed: Boolean,
        hasGiftPurchases: Boolean,
        newJourneyFlow: Boolean,
        hasFamilyPlan: Boolean,
    )
    fun presentPaywall()
    fun presentRecordingSwitch(enabled: Boolean)
    fun presentSharePopup()
    fun presentSuccessEmailSent(email: String)
    fun presentWinbackOffer()
    fun requestNotification()
}
