package com.lolaspeak.lolaspeak.modules.profile.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

interface ProfilePresenterInput {

    fun presentAchievement(item: AchievementItem, isNew: Boolean)
    fun presentActivityTime(time: Int)
    fun presentClose()
    fun presentCompetitionStart()
    fun presentFacebook()
    fun presentHallOfFame()
    fun presentHallOfFameCarousel(achievements: List<AchievementItem>)
    fun presentIconChangeModal(lastAvailableIconNumber: Int)
    fun presentInstagram()
    fun presentLeaderboard()
    fun presentLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData)
    fun presentLeaderboardUserEdit(avatar: String, username: String)
    fun presentLoaderState(visible: Boolean)
    fun presentLoginButtonEnabled(enabled: Boolean)
    fun presentLoginButtons(isAnonymousUser: Boolean)
    fun presentMainActivity(fromLogout: Boolean)
    fun presentPaywall()
    fun presentScrollToStreak()
    fun presentSettings()
    fun presentShareStreak(currentStreakCount: Int)
    fun presentStreakDayCompleted(streakProgress: StreakProgress)
    fun presentSuccessEmailSent(email: String)
    fun presentTiktok()
    fun presentUserStreak(streaksCount: Int, freezeCount: Int, streaks: List<StreakData>, challengeStreaksDays: List<Int>, challengeStreaksProgress: Int)
    fun presentUserStreakIconButtonHide()
    fun presentUserStreakIconButtonShow(iconResId: Int)
    fun presentWinbackOffer()
    fun presentWordsSpoken(wordsCount: Int)
    fun presentYourSubscription(subscribed: Boolean)
    fun presentYoutube()
}
