package com.lolaspeak.lolaspeak.modules.journey.model

import com.facebook.appevents.iap.InAppPurchaseConstants

data class JourneyItem(
    val courseId: Int,
    val coverImage: String,
    val coverVideo: String,
    val englishLevel: String,
    val id: Int,
    val improveEpisodesPronunciation: Boolean,
    val isGuidedSpeaking: Boolean,
    val isLoscarMode: Boolean,
    val itemId: Int,
    val largePreviewImage: String,
    val largePreviewVideo: String,
    val sectionName: String,
    val sectionNumber: Int,
    val type: JourneyItemType,
    val unitId: Int,
    val unitName: String,
    val unitNumber: Int,
    val useReadAndSpeakMode: Boolean,
    val state: JourneyItemState = JourneyItemState.UNDEFINED,
    var started: Boolean = false,
    val position: Int = 0,
    val trailType: JourneyItemTrailType = JourneyItemTrailType.NONE,
    val showChangeFilter: Boolean = false,
)
