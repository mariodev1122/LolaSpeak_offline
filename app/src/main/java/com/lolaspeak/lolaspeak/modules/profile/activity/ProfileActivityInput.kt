package com.lolaspeak.lolaspeak.modules.profile.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

interface ProfileActivityInput {

    fun displayAchievement(item: AchievementItem, isNew: Boolean)
    fun displayActivityTime(time: Int)
    fun displayClose()
    fun displayCompetitionStart()
    fun displayCourse(courseId: Int)
    fun displayFacebook()
    fun displayHallOfFame()
    fun displayHallOfFameCarousel(achievements: List<AchievementItem>)
    fun displayIconChangeModal(lastAvailableIconNumber: Int)
    fun displayInstagram()
    fun displayLeaderboard()
    fun displayLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData)
    fun displayLeaderboardUserEdit(avatar: String, username: String)
    fun displayLoaderState(visible: Boolean)
    fun displayLoginButtonEnabled(enabled: Boolean)
    fun displayLoginButtons(isAnonymousUser: Boolean)
    fun displayMainActivity(fromLogout: Boolean)
    fun displayPaywall()
    fun displayScrollToStreak()
    fun displaySettings()
    fun displayShareStreak(currentStreakCount: Int)
    fun displayStreakDayCompleted(streakProgress: StreakProgress)
    fun displaySuccessEmailSent(email: String)
    fun displayTiktok()
    fun displayUserStreak(streaksCount: Int, freezeCount: Int, streaks: List<StreakData>, challengeStreaksDays: List<Int>, challengeStreaksProgress: Int)
    fun displayUserStreakIconButtonHide()
    fun displayUserStreakIconButtonShow(iconResId: Int)
    fun displayWinbackOffer()
    fun displayWordsSpoken(wordsCount: Int)
    fun displayYourSubscription(subscribed: Boolean)
    fun displayYoutube()
}
