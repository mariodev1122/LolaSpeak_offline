package com.lolaspeak.lolaspeak.modules.review.presenter

import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Subtitles
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface ReviewPresenterInput {

    fun close()
    fun pause()
    fun play()
    fun presentIssueReportModal(episodeId: Int)
    fun presentLoadingProgress(progress: Int)
    fun presentProgress(progress: Int)
    fun presentRecognitionPhrase(text: String, indices: List<WordIndex>)
    fun presentSettingMenu(active: Boolean, translation: Boolean, parentPhrases: Boolean, translationIsNeeded: Boolean)
    fun presentSubtitles(subtitles: Subtitles)
    fun presentVideo(src: String, isNative: Boolean)
    fun seekTo(millis: Int)
}
