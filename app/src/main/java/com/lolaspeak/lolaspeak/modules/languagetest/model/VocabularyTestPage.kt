package com.lolaspeak.lolaspeak.modules.languagetest.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem

data class VocabularyTestPage(
    val level: VocabularyTestWordsLevel,
    val items: List<FirstLaunchListItem> = emptyList(),
)
