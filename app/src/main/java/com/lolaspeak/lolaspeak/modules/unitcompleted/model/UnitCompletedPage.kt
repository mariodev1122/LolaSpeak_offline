package com.lolaspeak.lolaspeak.modules.unitcompleted.model

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

data class UnitCompletedPage(
    val type: UnitCompletedPageType,
    val unitData: UnitData? = null,
    val sectionData: SectionData? = null,
    val earnedAward: AchievementItem? = null,
    val awardsInProgress: List<AchievementItem> = emptyList(),
    val leaderboardData: LeaderboardData? = null,
)
