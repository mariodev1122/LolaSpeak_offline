package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4

class JourneyData {
    val currentSectionName: String
    val currentSectionImage: String
    val currentSectionLessons: Int
    val journeySections: List<JourneySection>
    val nextSection: JourneyNextSection?
    val itemTypesDisablingAllowed: Boolean
    val hasRecentActivity: Boolean
    val streaksCount: Int
    val streakActivated: Boolean
    val congratulationNeeded: Boolean
    val unitsPassedCount: Int

    constructor(response: JourneyResponse) {
        currentSectionName = ""
        currentSectionImage = ""
        currentSectionLessons = 0
        journeySections = response.journeySections
        nextSection = null
        itemTypesDisablingAllowed = false
        hasRecentActivity = response.hasRecentActivity
        streaksCount = response.streaksCount
        streakActivated = response.streakActivated
        congratulationNeeded = response.congratulationNeeded
        unitsPassedCount = response.unitsPassedCount
    }

    constructor(response: JourneyResponseV4) {
        currentSectionName = response.journeySections.currentSection.name
        currentSectionImage = response.journeySections.currentSection.image ?: ""
        currentSectionLessons = response.journeySections.currentSection.units
            .flatMap { it.items }
            .size
        journeySections = listOf(response.journeySections.currentSection)
        nextSection = response.journeySections.nextSection
        itemTypesDisablingAllowed = response.journeySections.itemTypesDisablingAllowed
        hasRecentActivity = response.hasRecentActivity
        streaksCount = response.streaksCount
        streakActivated = response.streakActivated
        congratulationNeeded = response.congratulationNeeded
        unitsPassedCount = response.unitsPassedCount
    }
}
