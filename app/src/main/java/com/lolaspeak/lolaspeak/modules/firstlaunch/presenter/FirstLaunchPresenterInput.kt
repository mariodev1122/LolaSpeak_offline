package com.lolaspeak.lolaspeak.modules.firstlaunch.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData

interface FirstLaunchPresenterInput {

    fun presentBackButtonVisible(visible: Boolean)
    fun presentContinueButtonAsStart(showStartText: Boolean)
    fun presentContinueButtonEnabled(enabled: Boolean)
    fun presentEnglishLevelChangedBroadcast(englishLevel: EnglishLevel)
    fun presentEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String?, howId: Int?, userLevel: String)
    fun presentGoodCompanyStep(position: Int)
    fun presentGoodHandsStep(position: Int)
    fun presentGoodHandsVideoPause(position: Int)
    fun presentHowDidYouFindStep()
    fun presentKeyboardStateChanged(position: Int, visible: Boolean)
    fun presentLanguageTest(showExtendedTest: Boolean)
    fun presentNameStep(position: Int)
    fun presentPager(pages: List<FirstLaunchPageItem>)
    fun presentPersonalizingStep(position: Int, topics: List<Topic>)
    fun presentScreen(index: Int)
    fun presentSkipButtonVisible(visible: Boolean)
    fun presentSummaryStep(position: Int, username: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>)
    fun presentTips(tips: List<TipData>)
    fun presentWelcomeAboardHeader(position: Int, username: String)
    fun presentWelcomeVideoPause(position: Int)
    fun presentWelcomeVideoPlay(position: Int)
    fun requestNotificationPermission()
}
