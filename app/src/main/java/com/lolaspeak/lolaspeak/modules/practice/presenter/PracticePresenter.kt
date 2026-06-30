package com.lolaspeak.lolaspeak.modules.practice.presenter

import android.app.Activity
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference

class PracticePresenter(
    private val activity: WeakReference<PracticeActivityInput>,
) : PracticePresenterInput {

    override fun presentVideo(url: String) {
        activity.get()?.displayVideo(url)
    }

    override fun presentFirstEpisodeLocalVideo() {
        activity.get()?.displayFirstEpisodeLocalVideo()
    }

    override fun presentPressToSpeakWizard(visible: Boolean) {
        activity.get()?.displayPressToSpeakWizard(visible)
    }

    override fun presentSubtitlesSettingsWizard() {
        activity.get()?.displaySubtitlesSettingsWizard()
    }

    override fun presentAlignedText(index: Int) {
        activity.get()?.displayAlignedText(index)
    }

    override fun presentFavoritesScreen(
        episodeId: Int,
        episodeTitle: String,
        episodeSubtitle: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        packTitle: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        activity.get()?.displayFavoritesScreen(
            episodeId,
            episodeTitle,
            episodeSubtitle,
            wordsAddedSource,
            packId,
            packTitle,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun presentFavoritesButton(visible: Boolean) {
        activity.get()?.displayFavoritesButton(visible)
    }

    override fun presentActivityResult(result: Int) {
        activity.get()?.displayActivityResult(result)
    }

    override fun presentPracticeModeTooltip() {
        activity.get()?.displayPracticeModeTooltip()
    }

    override fun presentWordsCollectionSelector() {
        activity.get()?.displayWordsCollectionSelector()
    }

    override fun prepareAudioTracks(segments: List<SegmentData>) {
        val tracks = HashMap<Int, String>()
        segments.forEachIndexed { index, segmentData ->
            if (segmentData.recognition && segmentData.subtitlesAudio != null) {
                tracks[index] = segmentData.subtitlesAudio
            }
        }
        activity.get()?.prepareAudioTracks(tracks)
    }

    override fun presentCurrentProgress(progress: Int) {
        activity.get()?.displayCurrentProgress(progress)
    }

    override fun presentCurrentMode(mode: PracticeMode) {
        activity.get()?.displayMode(mode)
    }

    override fun presentCurrentModeLabel(mode: PracticeMode) {
        activity.get()?.displayModeLabel(mode)
    }

    override fun presentSubtitles(subtitles: SubtitlesService.Subtitles) {
        activity.get()?.displaySubtitles(subtitles)
    }

    override fun presentCurrentState(state: PracticeState, mode: PracticeMode) {
        activity.get()?.displayCurrentState(state, mode)
    }

    override fun presentSegmentProgress(percent: Float) {
        activity.get()?.displaySegmentProgress(percent)
    }

    override fun seekVideoTo(milliseconds: Int) {
        activity.get()?.seekVideoTo(milliseconds)
    }

    override fun presentRecognitionPhrase(indices: List<WordIndex>, hiddenIndices: List<WordIndex>) {
        activity.get()?.displayRecognitionPhrase(indices, hiddenIndices)
    }

    override fun presentSpeakAnimation(active: Boolean) {
        activity.get()?.displaySpeakAnimation(active)
    }

    override fun presentRateState(active: Boolean) {
        activity.get()?.displayRateState(active)
    }

    override fun playAudio(index: Int) {
        activity.get()?.playAudio(index)
    }

    override fun presentAudioWave(amplitude: Int) {
        activity.get()?.displayAudioWave(amplitude)
    }

    override fun pauseAudio() {
        activity.get()?.pauseAudio()
    }

    override fun presentAudioProgress(progress: Int) {
        activity.get()?.displayAudioProgress(progress)
    }

    override fun presentHiddenWords(indices: List<WordIndex>) {
        activity.get()?.displayHiddenWords(indices)
    }

    override fun presentCloseMenu(visible: Boolean) {
        activity.get()?.displayCloseMenu(visible)
    }

    override fun presentSettingMenu(
        active: Boolean,
        translation: Boolean,
        parentPhrases: Boolean,
        translationIsNeeded: Boolean,
    ) {
        activity.get()?.displaySettingMenu(active, translation, parentPhrases, translationIsNeeded)
    }

    override fun leaveEpisode() {
        activity.get()?.leaveEpisode()
    }

    override fun presentModesSetting(visible: Boolean) {
        activity.get()?.displayModesSetting(visible)
    }

    override fun destroy() {
        activity.get()?.destroy()
    }

    override fun presentShuffleMode(enabled: Boolean) {
        activity.get()?.displayShuffleMode(enabled)
    }

    override fun congratulate() {
        activity.get()?.congratulate()
    }

    override fun backToEpisodeInfo() {
        activity.get()?.backToEpisodeInfo()
    }

    override fun presentRewardActivity(
        episodeId: Int,
        episodeTitle: String,
        quality: Int,
        isOscarMode: Boolean,
        isTrainingMode: Boolean,
        episodesCount: Int,
        finishedEpisodesCount: Int,
        successVideoUrl: String,
        pronunciationScore: Int,
        smoothness: Int,
        intonation: Int,
    ) {
        activity.get()?.displayRewardActivity(
            episodeId,
            episodeTitle,
            quality,
            isOscarMode,
            isTrainingMode,
            episodesCount,
            finishedEpisodesCount,
            successVideoUrl,
            pronunciationScore,
            smoothness,
            intonation,
        )
    }

    override fun presentCounter(counter: String, isOscarMode: Boolean) {
        val input = activity.get() as? Activity ?: return
        val label = if (isOscarMode) {
            input.resources.getString(R.string.screen_episodes_countdown_oscar_title)
        } else {
            input.resources.getString(R.string.screen_episodes_countdown_training_title)
        }
        activity.get()?.displayCounter(counter, label)
    }

    override fun presentRepeat() {
        activity.get()?.repeatEpisode()
    }

    override fun presentTextToSpeech(text: String) {
        activity.get()?.textToSpeech(text)
    }

    override fun presentTextToSpeechEnabled(enabled: Boolean) {
        activity.get()?.setTextToSpeechEnabled(enabled)
    }

    override fun presentTooFastWizard(visible: Boolean) {
        activity.get()?.displayTooFastWizard(visible)
    }

    override fun presentIssueReportModal(episodeId: Int) {
        activity.get()?.displayIssueReportModal(episodeId)
    }
}
