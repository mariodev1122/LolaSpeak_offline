package com.lolaspeak.lolaspeak.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.receivers.BootCompletedReceiver
import com.lolaspeak.lolaspeak.receivers.DailyAlarmReceiver
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import java.util.Calendar

object ScheduledNotificationHelper {
    val INSTANCE: ScheduledNotificationHelper get() = this

    const val ALARM_TYPE_EXTRA = "alarm_type"
    const val ALARM_TYPE_PRACTICE = 100
    const val ALARM_TYPE_STREAK = 101
    const val ALARM_TYPE_FREEZE = 102
    const val NOTIFICATION_TEXT_EXTRA = "notification_text"

    fun scheduleDailyNotifications(context: Context) {
        val localStorage = LocalStorage.createInstance(context)
        val alarmManager = getAlarmManager(context)

        val practiceCalendar = Calendar.getInstance().apply {
            timeInMillis = System.currentTimeMillis()
            set(Calendar.HOUR_OF_DAY, localStorage.dailyNotificationTime.hours)
            set(Calendar.MINUTE, localStorage.dailyNotificationTime.minutes)
        }
        alarmManager?.setInexactRepeating(
            AlarmManager.RTC_WAKEUP,
            practiceCalendar.timeInMillis,
            AlarmManager.INTERVAL_DAY,
            createDailyAlarmIntent(context, ALARM_TYPE_PRACTICE),
        )

        val freezeCalendar = Calendar.getInstance().apply {
            timeInMillis = System.currentTimeMillis()
            set(Calendar.HOUR_OF_DAY, 10)
            set(Calendar.MINUTE, 0)
        }
        alarmManager?.setInexactRepeating(
            AlarmManager.RTC_WAKEUP,
            freezeCalendar.timeInMillis,
            AlarmManager.INTERVAL_DAY,
            createDailyAlarmIntent(context, ALARM_TYPE_FREEZE),
        )

        val streakCalendar = Calendar.getInstance().apply {
            timeInMillis = System.currentTimeMillis()
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 0)
        }
        alarmManager?.setInexactRepeating(
            AlarmManager.RTC_WAKEUP,
            streakCalendar.timeInMillis,
            AlarmManager.INTERVAL_DAY,
            createDailyAlarmIntent(context, ALARM_TYPE_STREAK),
        )
    }

    private fun createDailyAlarmIntent(context: Context, alarmType: Int): PendingIntent {
        val intent = Intent(context, DailyAlarmReceiver::class.java).apply {
            putExtra(ALARM_TYPE_EXTRA, alarmType)
        }
        return PendingIntent.getBroadcast(
            context,
            alarmType,
            intent,
            createAlarmIntentFlags(),
        )
    }

    private fun createAlarmIntentFlags(): Int =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        } else {
            PendingIntent.FLAG_UPDATE_CURRENT
        }

    fun cancelDailyNotifications(context: Context) {
        val alarmManager = getAlarmManager(context)
        alarmManager?.cancel(createDailyAlarmIntent(context, ALARM_TYPE_PRACTICE))
        alarmManager?.cancel(createDailyAlarmIntent(context, ALARM_TYPE_FREEZE))
        alarmManager?.cancel(createDailyAlarmIntent(context, ALARM_TYPE_STREAK))
    }

    private fun getAlarmManager(context: Context): AlarmManager? =
        context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager

    fun enableBootReceiver(context: Context) {
        val componentName = ComponentName(context, BootCompletedReceiver::class.java)
        context.packageManager.setComponentEnabledSetting(
            componentName,
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP,
        )
    }

    fun disableBootReceiver(context: Context) {
        val componentName = ComponentName(context, BootCompletedReceiver::class.java)
        context.packageManager.setComponentEnabledSetting(
            componentName,
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP,
        )
    }

    fun sendNotification(
        context: Context,
        requestCode: Int,
        title: String,
        text: String,
        channelId: String,
    ) {
        val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        } else {
            PendingIntent.FLAG_UPDATE_CURRENT
        }
        val intent = Intent(context, MainActivity::class.java).apply {
            this.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra(NOTIFICATION_TEXT_EXTRA, text)
        }
        val pendingIntent = PendingIntent.getActivity(context, requestCode, intent, flags)
        NotificationHelper.notify(context, pendingIntent, title, text, channelId)
    }
}
