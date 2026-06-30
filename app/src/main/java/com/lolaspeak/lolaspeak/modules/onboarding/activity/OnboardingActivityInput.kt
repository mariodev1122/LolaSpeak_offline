package com.lolaspeak.lolaspeak.modules.onboarding.activity

import android.net.Uri
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Subtitles
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface OnboardingActivityInput {

    fun congratulate()
    fun displayCurrentProgress(percents: Int)
    fun displayCurrentState(state: PracticeState)
    fun displayFirstLaunchScreen()
    fun displayPermissionsRequest()
    fun displayPressToSpeakTooltip(visible: Boolean)
    fun displayRecognitionPhrase(indices: List<WordIndex>)
    fun displaySegmentProgress(percent: Float)
    fun displaySpeakAnimation(active: Boolean)
    fun displaySubtitles(subtitles: Subtitles)
    fun displayVideo(rawId: Int)
    fun displayVideo(uri: Uri)
    fun hideRewindForwardButton()
    fun mute()
    fun seekVideoTo(milliseconds: Int)
    fun stop()
    fun toggleWatchingReviewLabel(visible: Boolean)
    fun unMute()
}
