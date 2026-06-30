package com.lolaspeak.lolaspeak.modules.recent.model

import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class RecentPeriodKind(val dbName: String) {
    TODAY("TODAY"),
    YESTERDAY("YESTERDAY"),
    EARLIER("EARLIER");

    @get:StringRes
    val labelResId: Int
        get() = when (this) {
            TODAY -> R.string.screen_recent_section_today_label
            YESTERDAY -> R.string.screen_recent_section_yesterday_label
            EARLIER -> R.string.screen_recent_section_earlier_label
        }

    companion object {
        fun fromDbName(dbName: String): RecentPeriodKind =
            entries.find { it.dbName == dbName } ?: EARLIER
    }
}
