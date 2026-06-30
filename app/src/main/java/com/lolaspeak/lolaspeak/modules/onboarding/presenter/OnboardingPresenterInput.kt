package com.lolaspeak.lolaspeak.modules.onboarding.presenter

import android.net.Uri
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Subtitles
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface OnboardingPresenterInput {

    fun congratulate()
    fun hideRewindForwardButton()
    fun mute()
    fun presentCurrentProgress(percents: Int)
    fun presentCurrentState(state: PracticeState)
    fun presentFirstLaunchScreen()
    fun presentPermissionsRequest()
    fun presentPressToSpeakTooltip(visible: Boolean)
    fun presentRecognitionPhrase(indices: List<WordIndex>)
    fun presentSegmentProgress(percent: Float)
    fun presentSpeakAnimation(active: Boolean)
    fun presentSubtitles(subtitles: Subtitles)
    fun presentVideo(rawId: Int)
    fun presentVideo(uri: Uri)
    fun seekVideoTo(milliseconds: Int)
    fun stop()
    fun toggleWatchingReviewLabel(visible: Boolean)
    fun unMute()
}
