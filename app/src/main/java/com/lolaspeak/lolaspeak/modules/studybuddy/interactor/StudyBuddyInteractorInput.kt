package com.lolaspeak.lolaspeak.modules.studybuddy.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface StudyBuddyInteractorInput {
    fun checkMediaVolume(mediaVolumeMuted: Boolean)
    fun initialize()
    fun initializeAudioRecorder()
    fun newPracticeFromReward()
    fun onAudioPlaybackEnded()
    fun onPermissionResult(granted: Boolean)
    fun releaseAudioRecorder()
    fun releaseSimpleRecognizer()
    fun reportIssue()
    fun requestClose()
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int)
    fun requestHint()
    fun requestHintAudio()
    fun requestMistakeDetails()
    fun requestPause()
    fun requestPermissions()
    fun requestResume()
    fun requestSkip()
    fun requestToRepeatTask()
    fun requestWordsCollectionSelector()
    fun trackCloseEvent()
    fun trackPauseEvent()
    fun tryAgainFromReward()
}
