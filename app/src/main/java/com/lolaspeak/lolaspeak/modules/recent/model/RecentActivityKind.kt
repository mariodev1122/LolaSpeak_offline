package com.lolaspeak.lolaspeak.modules.recent.model

import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class RecentActivityKind(val dbName: String) {
    EPISODE("EPISODE"),
    TIP("TIP"),
    JOURNEY_VIDEO("JOURNEY_VIDEO"),
    INBOX_VIDEO("INBOX_VIDEO"),
    WATCH_VIDEO("WATCH_VIDEO"),
    JOURNEY_PRONUNCIATION_PACK("JOURNEY_PRONUNCIATION_PACK"),
    SPEAK_PRONUNCIATION_PACK("SPEAK_PRONUNCIATION_PACK");

    @get:StringRes
    val labelResId: Int
        get() = when (this) {
            EPISODE -> R.string.content_kind_episode
            TIP -> R.string.content_kind_tips
            JOURNEY_VIDEO, INBOX_VIDEO, WATCH_VIDEO -> R.string.content_kind_watch
            JOURNEY_PRONUNCIATION_PACK, SPEAK_PRONUNCIATION_PACK -> R.string.content_kind_pronunciation
        }

    companion object {
        fun fromDbName(dbName: String): RecentActivityKind =
            entries.find { it.dbName == dbName } ?: EPISODE
    }
}
