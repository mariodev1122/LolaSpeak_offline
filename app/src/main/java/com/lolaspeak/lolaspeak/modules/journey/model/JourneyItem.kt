package com.lolaspeak.lolaspeak.modules.journey.model


data class JourneyItem(
    val courseId: Int? = null,
    val coverImage: String = "",
    val coverVideo: String = "",
    val englishLevel: String = "",
    val id: Int = 0,
    val improveEpisodesPronunciation: Boolean = false,
    val isGuidedSpeaking: Boolean = false,
    val isLoscarMode: Boolean = false,
    val itemId: Int = 0,
    val largePreviewImage: String = "",
    val largePreviewVideo: String = "",
    val sectionName: String = "",
    val sectionNumber: Int = 0,
    val type: JourneyItemType,
    val unitId: Int = 0,
    val unitName: String = "",
    val unitNumber: Int = 0,
    val useReadAndSpeakMode: Boolean = false,
    var state: JourneyItemState,
    var started: Boolean = false,
    var position: Int = 0,
    var trailType: JourneyItemTrailType = JourneyItemTrailType.STRAIGHT,
    var showChangeFilter: Boolean = false
)
