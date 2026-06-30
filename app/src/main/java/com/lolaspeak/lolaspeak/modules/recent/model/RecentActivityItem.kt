package com.lolaspeak.lolaspeak.modules.recent.model

data class RecentActivityItem(
    var id: Int = 0,
    var name: String? = null,
    var nameResId: Int = 0,
    var kind: RecentActivityKind? = null,
    var header: String? = null,
    var headerResId: Int = 0,
    var imageUrl: String? = null,
    var isDateItem: Boolean = false,
    var dateGroup: RecentPeriodKind? = null,
    var available: Boolean = false,
)
