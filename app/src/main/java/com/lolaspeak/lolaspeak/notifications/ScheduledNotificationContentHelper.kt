package com.lolaspeak.lolaspeak.notifications

import android.content.Context
import android.content.res.Configuration
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.dayBefore
import com.lolaspeak.lolaspeak.extensions.startOfDay
import com.lolaspeak.lolaspeak.extensions.toShortDateString
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.profile.model.UserStreakState
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.Date
import java.util.Locale
import kotlin.random.Random

object ScheduledNotificationContentHelper {

    fun updateLastActivity(localStorage: LocalStorageInput) {
        localStorage.lastActivityDayMillis = Date().startOfDay.time
    }

    suspend fun getFreezeNotificationContent(context: Context): NotificationContent? {
        val localStorage = LocalStorage.createInstance(context)
        val localizedContext = getLocalizedContext(context, localStorage.currentLanguage)

        val notificationInfo = try {
            NetworkApi.INSTANCE.service.getNotificationInfo()
        } catch (_: Exception) {
            null
        } ?: return null

        val yesterday = Date().dayBefore.toShortDateString()
        val yesterdayStreak = notificationInfo.streaks.find { it.date == yesterday } ?: return null
        if (!yesterdayStreak.isFreeze) return null

        val title = StringRandomizer.getRandom(
            localizedContext.resources.getStringArray(R.array.notifications_used_freeze_title),
        )
        val text = StringRandomizer.getRandom(
            localizedContext.resources.getStringArray(R.array.notifications_used_freeze_subtitle),
        )
        return NotificationContent(title, text)
    }

    suspend fun getStreakNotificationContent(context: Context): NotificationContent? {
        val localStorage = LocalStorage.createInstance(context)
        val localizedContext = getLocalizedContext(context, localStorage.currentLanguage)

        val notificationInfo = try {
            NetworkApi.INSTANCE.service.getNotificationInfo()
        } catch (_: Exception) {
            null
        } ?: return null

        val today = Date().toShortDateString()
        val yesterday = Date().dayBefore.toShortDateString()
        val todayStreak = notificationInfo.streaks.find { it.date == today } ?: return null
        val yesterdayStreak = notificationInfo.streaks.find { it.date == yesterday } ?: return null

        if (UserStreakState.parse(todayStreak.state) != UserStreakState.FUTURE) return null
        if (UserStreakState.parse(yesterdayStreak.state) != UserStreakState.ACTIVE &&
            !yesterdayStreak.isFreeze
        ) {
            return null
        }

        val title = StringRandomizer.getRandom(
            localizedContext.resources.getStringArray(R.array.notifications_lose_streak_title),
        )
        val text = localizedContext.getString(R.string.notifications_lose_streak_subtitle)
        return NotificationContent(title, text)
    }

    suspend fun getPracticeNotificationContent(context: Context): NotificationContent? {
        val localStorage = LocalStorage.createInstance(context)
        val localizedContext = getLocalizedContext(context, localStorage.currentLanguage)
        val daysAfterLastActivity = getDaysCountAfterLastActivity(localStorage.lastActivityDayMillis)

        if (daysAfterLastActivity >= 8) {
            return getFallbackNotificationContent8DaysPlus(localizedContext, daysAfterLastActivity)
        }

        val notificationInfo = try {
            NetworkApi.INSTANCE.service.getNotificationInfo()
        } catch (_: Exception) {
            null
        }

        if (notificationInfo == null || !notificationInfo.notificationEnabled) {
            return getFallbackNotificationContent(localizedContext)
        }

        val dayNumber = ((daysAfterLastActivity - 1) % 3) + 1
        val content = when (notificationInfo.type) {
            "EPISODE" -> getEpisodeContent(localizedContext, notificationInfo.title, dayNumber)
            "PRONUNCIATION" -> getPronunciationContent(localizedContext, notificationInfo.title, dayNumber)
            "TIPS", "WATCH_VIDEOS" -> getTipsContent(localizedContext, notificationInfo.title, dayNumber)
            else -> null
        }
        return content ?: getFallbackNotificationContent(localizedContext)
    }

    private fun getLocalizedContext(context: Context, currentLanguage: String): Context {
        val configuration = Configuration(context.resources.configuration)
        configuration.setLocale(Locale(currentLanguage))
        return context.createConfigurationContext(configuration)
    }

    private fun getEpisodeContent(
        localizedContext: Context,
        contentText: String,
        dayNumber: Int,
    ): NotificationContent? {
        val titleIndex = if (dayNumber == 1 || dayNumber == 3) 1 else 0
        val titles = localizedContext.resources.getStringArray(R.array.notifications_daily_episode_title)
        val texts = localizedContext.resources.getStringArray(R.array.notifications_daily_episode_text)
        val title = titles.getOrNull(titleIndex) ?: return null
        val textTemplate = texts.getOrNull(titleIndex) ?: return null
        return NotificationContent(title, textTemplate.format(contentText))
    }

    private fun getPronunciationContent(
        localizedContext: Context,
        contentText: String,
        dayNumber: Int,
    ): NotificationContent? {
        val titleIndex = when (dayNumber) {
            1 -> 2
            2 -> 0
            else -> 1
        }
        val textIndex = if (dayNumber == 1 || dayNumber == 3) 2 else 0
        val titles = localizedContext.resources.getStringArray(R.array.notifications_daily_pronunciation_title)
        val texts = localizedContext.resources.getStringArray(R.array.notifications_daily_pronunciation_text)
        val title = titles.getOrNull(titleIndex) ?: return null
        val textTemplate = texts.getOrNull(textIndex) ?: return null
        return NotificationContent(title, textTemplate.format(contentText))
    }

    private fun getTipsContent(
        localizedContext: Context,
        contentText: String,
        dayNumber: Int,
    ): NotificationContent? {
        val titleIndex = dayNumber - 1
        val textIndex = if (dayNumber == 1) 0 else 2
        val titles = localizedContext.resources.getStringArray(R.array.notifications_daily_watch_title)
        val texts = localizedContext.resources.getStringArray(R.array.notifications_daily_watch_text)
        val title = titles.getOrNull(titleIndex) ?: return null
        val textTemplate = texts.getOrNull(textIndex) ?: return null
        return NotificationContent(title, textTemplate.format(contentText))
    }

    private fun getFallbackNotificationContent(localizedContext: Context): NotificationContent? {
        val randomIndex = (0..5).random(Random.Default)
        val titles = localizedContext.resources.getStringArray(R.array.notifications_daily_fallback_title)
        val texts = localizedContext.resources.getStringArray(R.array.notifications_daily_fallback_text)
        val title = titles.getOrNull(randomIndex) ?: return null
        val text = texts.getOrNull(randomIndex) ?: return null
        return NotificationContent(title, text)
    }

    private fun getFallbackNotificationContent8DaysPlus(
        localizedContext: Context,
        daysAfterLastLaunch: Int,
    ): NotificationContent? {
        val titles = localizedContext.resources.getStringArray(R.array.notifications_daily_fallback_title)
        val texts = localizedContext.resources.getStringArray(R.array.notifications_daily_fallback_text)
        val title = when (daysAfterLastLaunch) {
            8 -> titles.getOrNull(0)
            20 -> titles.getOrNull(1)
            40 -> titles.getOrNull(2)
            60, 200 -> titles.getOrNull(3)
            80, 300 -> titles.getOrNull(4)
            120, 400 -> titles.getOrNull(5)
            else -> null
        }
        val text = when (daysAfterLastLaunch) {
            8 -> texts.getOrNull(0)
            20 -> texts.getOrNull(1)
            40 -> texts.getOrNull(2)
            60, 200 -> texts.getOrNull(3)
            80, 300 -> texts.getOrNull(4)
            120, 400 -> texts.getOrNull(5)
            else -> null
        }
        return if (title != null && text != null) NotificationContent(title, text) else null
    }

    private fun getDaysCountAfterLastActivity(lastLaunchTime: Long): Int {
        return ((Date().time - lastLaunchTime) / 86_400_000L).toInt()
    }

    data class NotificationContent(
        val title: String,
        val text: String,
    )
}
