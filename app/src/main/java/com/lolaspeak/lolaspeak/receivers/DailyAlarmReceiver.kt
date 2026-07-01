package com.lolaspeak.lolaspeak.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.lolaspeak.lolaspeak.extensions.goAsync
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper

class DailyAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        goAsync {
            val alarmType = intent.getIntExtra(ScheduledNotificationHelper.ALARM_TYPE_EXTRA, 0)
            val content = when (alarmType) {
                ScheduledNotificationHelper.ALARM_TYPE_PRACTICE ->
                    ScheduledNotificationContentHelper.getPracticeNotificationContent(context)
                ScheduledNotificationHelper.ALARM_TYPE_STREAK ->
                    ScheduledNotificationContentHelper.getStreakNotificationContent(context)
                ScheduledNotificationHelper.ALARM_TYPE_FREEZE ->
                    ScheduledNotificationContentHelper.getFreezeNotificationContent(context)
                else -> null
            } ?: return@goAsync
            ScheduledNotificationHelper.sendNotification(
                context,
                alarmType,
                content.title,
                content.text,
                "lola.lola.local",
            )
        }
    }
}
