package com.lolaspeak.lolaspeak.modules.englishlevel.activity

import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

interface EnglishLevelActivityInput {

    fun close(): Unit
    fun displayActivityResult(selectedEnglishLevel: EnglishLevel): Unit
    fun displayDetailsScreen(englishLevelDetails: EnglishLevelDetails): Unit
    fun displayEnglishLevelChangedBroadcast(selectedEnglishLevel: EnglishLevel): Unit
    fun displayEnglishLevelItems(items: List<EnglishLevelItem>): Unit
}
