package com.lolaspeak.lolaspeak.modules.journeysettings.model

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType

data class JourneySettingsItem(
    val itemType: JourneyItemType,
    val disabled: Boolean
)
