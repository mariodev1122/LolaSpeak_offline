package com.lolaspeak.lolaspeak.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget

class ApplicationUpdateReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_MY_PACKAGE_REPLACED) {
            DailyWordsWidget.redrawWidgets(context)
        }
    }
}
