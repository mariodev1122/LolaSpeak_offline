package com.lolaspeak.lolaspeak.modules.appiconselector.model

import com.lolaspeak.lolaspeak.R

class AppIconSelectorHelper private constructor() {
    val appIcons: List<AppIcon> = listOf(
        AppIcon(id = -1, component = "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityDefaultIcon", iconResource = R.drawable.icon_lola_default),
        AppIcon(id = 0, component = "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon0", iconResource = R.drawable.icon_lola_0),
        AppIcon(id = 1, component = "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon1", iconResource = R.drawable.icon_lola_1),
        AppIcon(id = 2, component = "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon2", iconResource = R.drawable.icon_lola_2),
        AppIcon(id = 3, component = "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon3", iconResource = R.drawable.icon_lola_3),
        AppIcon(id = 4, component = "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon4", iconResource = R.drawable.icon_lola_4),
    )

    fun hasIcon(iconId: Int): Boolean = appIcons.any { it.id == iconId }

    fun getIconData(iconId: Int): AppIcon =
        appIcons.find { it.id == iconId } ?: appIcons.first()

    fun getAvailableIcons(lastAvailableIconNumber: Int): List<AppIcon> {
        if (lastAvailableIconNumber < 0) return emptyList()
        return appIcons.takeWhile { it.id <= lastAvailableIconNumber }
    }

    companion object {
        @JvmField
        val INSTANCE = AppIconSelectorHelper()
    }
}
