package com.lolaspeak.lolaspeak.modules.languages.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem

interface LanguagesInteractorInput {

    fun chooseLanguage(item: FirstLaunchListItem): Unit
    fun initialize(userLanguages: List<String>): Unit
    fun requestApply(): Unit
    fun requestClose(): Unit
}
