package com.lolaspeak.lolaspeak.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper

class BootCompletedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED || context == null) {
            return
        }
        ScheduledNotificationHelper.scheduleDailyNotifications(context)
    }
}
