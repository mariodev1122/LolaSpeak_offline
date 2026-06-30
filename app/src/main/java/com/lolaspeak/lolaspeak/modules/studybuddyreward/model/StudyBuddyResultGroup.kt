package com.lolaspeak.lolaspeak.modules.studybuddyreward.model

data class StudyBuddyResultGroup(
    val items: List<StudyBuddyResultItem>,
    val isCorrect: Boolean,
    var isExpanded: Boolean = false,
)
