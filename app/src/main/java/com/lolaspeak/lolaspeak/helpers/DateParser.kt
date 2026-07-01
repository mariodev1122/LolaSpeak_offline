package com.lolaspeak.lolaspeak.helpers

import java.text.SimpleDateFormat
import java.util.Date

object DateParser {
    @JvmField
    val dateFormat = SimpleDateFormat("yyyy-MM-dd")

    fun fromShortDateString(fromStr: String): Date? =
        try {
            dateFormat.parse(fromStr)
        } catch (_: Exception) {
            null
        }
}
