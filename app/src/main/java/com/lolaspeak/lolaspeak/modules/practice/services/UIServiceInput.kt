package com.lolaspeak.lolaspeak.modules.practice.services

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState

interface UIServiceInput {
    fun setMode(practiceMode: PracticeMode)

    fun setNonePauseMode(nonePauseMode: Boolean)

    fun setState(practiceState: PracticeState)

    fun setSubtitlesState(titleState: TitleState, translationState: TitleState)
}
