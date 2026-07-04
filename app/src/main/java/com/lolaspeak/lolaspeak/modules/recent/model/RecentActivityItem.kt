package com.lolaspeak.lolaspeak.modules.recent.model

data class RecentActivityItem(
    var id: Int = 0,
    var name: String = "",
    var nameResId: Int = 0,
    val kind: RecentActivityKind? = null,
    var header: String = "",
    var headerResId: Int = 0,
    var imageUrl: String? = null,
    var isDateItem: Boolean = false,
    val dateGroup: RecentPeriodKind? = null,
    var available: Boolean = false
)
