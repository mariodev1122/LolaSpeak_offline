package com.lolaspeak.lolaspeak.modules.appiconselector.fragment

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem

interface AppIconSelectorFragmentInput {

    fun close(): Unit
    fun displayIconChange(selectedIconId: Int): Unit
    fun displayIcons(models: List<AppIconItem>): Unit
}
