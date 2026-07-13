package com.lolaspeak.lolaspeak.modules.changelanguage.interactor

import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType

interface ChangeLanguageInteractorInput {

    fun close()
    fun deleteNativeLanguage()
    fun initialize()
    fun requestLanguagesScreen(screenType: LanguagesScreenType)
}
