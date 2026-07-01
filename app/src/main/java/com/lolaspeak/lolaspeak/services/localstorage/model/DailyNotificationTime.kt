package com.lolaspeak.lolaspeak.services.localstorage.model

class DailyNotificationTime(
    var hours: Int,
    var minutes: Int,
) {
    override fun toString(): String {
        val hoursStr = if (hours < 10) "0$hours" else hours.toString()
        val minutesStr = if (minutes < 10) "0$minutes" else minutes.toString()
        return "$hoursStr:$minutesStr"
    }
}
