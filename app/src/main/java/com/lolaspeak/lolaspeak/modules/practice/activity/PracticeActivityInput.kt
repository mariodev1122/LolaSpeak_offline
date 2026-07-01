package com.lolaspeak.lolaspeak.modules.practice.activity;

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public interface PracticeActivityInput {
    void backToEpisodeInfo();

    void congratulate();

    void destroy();

    void displayActivityResult(int i);

    void displayAlignedText(int i);

    void displayAudioProgress(int i);

    void displayAudioWave(int i);

    void displayCloseMenu(boolean z);

    void displayCounter(String str, String str2);

    void displayCurrentProgress(int i);

    void displayCurrentState(PracticeState practiceState, PracticeMode practiceMode);

    void displayFavoritesButton(boolean z);

    void displayFavoritesScreen(int i, String str, String str2, FavoritesWordsAddedSource favoritesWordsAddedSource, int i2, String str3, WordsCollectionKind wordsCollectionKind, int i3);

    void displayFirstEpisodeLocalVideo();

    void displayHiddenWords(List<WordIndex> list);

    void displayIssueReportModal(int i);

    void displayMode(PracticeMode practiceMode);

    void displayModeLabel(PracticeMode practiceMode);

    void displayModesSetting(boolean z);

    void displayPracticeModeTooltip();

    void displayPressToSpeakWizard(boolean z);

    void displayRateState(boolean z);

    void displayRecognitionPhrase(List<WordIndex> list, List<WordIndex> list2);

    void displayRewardActivity(int i, String str, int i2, boolean z, boolean z2, int i3, int i4, String str2, int i5, int i6, int i7);

    void displaySegmentProgress(float f);

    void displaySettingMenu(boolean z, boolean z2, boolean z3, boolean z4);

    void displayShuffleMode(boolean z);

    void displaySpeakAnimation(boolean z);

    void displaySubtitles(SubtitlesService.Subtitles subtitles);

    void displaySubtitlesSettingsWizard();

    void displayTooFastWizard(boolean z);

    void displayVideo(String str);

    void displayWordsCollectionSelector();

    void leaveEpisode();

    void pauseAudio();

    void playAudio(int i);

    void prepareAudioTracks(Map<Integer, String> map);

    void repeatEpisode();

    void seekVideoTo(int i);

    void setTextToSpeechEnabled(Boolean bool);

    void textToSpeech(String str);
}
