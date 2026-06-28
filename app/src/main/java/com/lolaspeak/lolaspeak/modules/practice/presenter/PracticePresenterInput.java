package com.lolaspeak.lolaspeak.modules.practice.presenter;

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;

/* loaded from: classes5.dex */
public interface PracticePresenterInput {
    void backToEpisodeInfo();

    void congratulate();

    void destroy();

    void leaveEpisode();

    void pauseAudio();

    void playAudio(int i);

    void prepareAudioTracks(List<SegmentData> list);

    void presentActivityResult(int i);

    void presentAlignedText(int i);

    void presentAudioProgress(int i);

    void presentAudioWave(int i);

    void presentCloseMenu(boolean z);

    void presentCounter(String str, boolean z);

    void presentCurrentMode(PracticeMode practiceMode);

    void presentCurrentModeLabel(PracticeMode practiceMode);

    void presentCurrentProgress(int i);

    void presentCurrentState(PracticeState practiceState, PracticeMode practiceMode);

    void presentFavoritesButton(boolean z);

    void presentFavoritesScreen(int i, String str, String str2, FavoritesWordsAddedSource favoritesWordsAddedSource, int i2, String str3, WordsCollectionKind wordsCollectionKind, int i3);

    void presentFirstEpisodeLocalVideo();

    void presentHiddenWords(List<WordIndex> list);

    void presentIssueReportModal(int i);

    void presentModesSetting(boolean z);

    void presentPracticeModeTooltip();

    void presentPressToSpeakWizard(boolean z);

    void presentRateState(boolean z);

    void presentRecognitionPhrase(List<WordIndex> list, List<WordIndex> list2);

    void presentRepeat();

    void presentRewardActivity(int i, String str, int i2, boolean z, boolean z2, int i3, int i4, String str2, int i5, int i6, int i7);

    void presentSegmentProgress(float f);

    void presentSettingMenu(boolean z, boolean z2, boolean z3, boolean z4);

    void presentShuffleMode(boolean z);

    void presentSpeakAnimation(boolean z);

    void presentSubtitles(SubtitlesService.Subtitles subtitles);

    void presentSubtitlesSettingsWizard();

    void presentTextToSpeech(String str);

    void presentTextToSpeechEnabled(boolean z);

    void presentTooFastWizard(boolean z);

    void presentVideo(String str);

    void presentWordsCollectionSelector();

    void seekVideoTo(int i);
}
