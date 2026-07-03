package com.lolaspeak.lolaspeak.modules.freespeaking.model


data class ProgramSectionsScrollingParams(
    val isScrollingNeeded: Boolean,
    val scrollToItemIndex: Int,
    val scrollToSectionIndex: Int
)
