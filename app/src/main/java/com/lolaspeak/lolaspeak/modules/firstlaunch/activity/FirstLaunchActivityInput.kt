package com.lolaspeak.lolaspeak.modules.firstlaunch.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData

interface FirstLaunchActivityInput {

    fun displayBackButtonVisible(visible: Boolean)
    fun displayContinueButtonAsStart(showStartText: Boolean)
    fun displayContinueButtonEnabled(enabled: Boolean)
    fun displayEnglishLevelChangedBroadcast(englishLevel: EnglishLevel)
    fun displayEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String?, howId: Int?, userLevel: String)
    fun displayGoodCompanyStep(position: Int)
    fun displayGoodHandsStep(position: Int)
    fun displayGoodHandsVideoPause(position: Int)
    fun displayHowDidYouFindStep()
    fun displayKeyboardStateChanged(position: Int, visible: Boolean)
    fun displayLanguageTest(showExtendedTest: Boolean)
    fun displayNameStep(position: Int)
    fun displayPager(pages: List<FirstLaunchPageItem>)
    fun displayPersonalizingStep(position: Int, topics: List<Topic>)
    fun displayScreen(step: Int)
    fun displaySkipButtonVisible(visible: Boolean)
    fun displaySummaryStep(position: Int, username: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>)
    fun displayTips(tips: List<TipData>)
    fun displayWelcomeAboardHeader(position: Int, name: String)
    fun displayWelcomeVideoPause(position: Int)
    fun displayWelcomeVideoPlay(position: Int)
    fun requestNotification()
}
