package com.lolaspeak.lolaspeak.modules.appiconselector.presenter

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem

interface AppIconSelectorPresenterInput {

    fun close(): Unit
    fun presentIconChange(selectedIconId: Int): Unit
    fun presentIcons(models: List<AppIconItem>): Unit
}
