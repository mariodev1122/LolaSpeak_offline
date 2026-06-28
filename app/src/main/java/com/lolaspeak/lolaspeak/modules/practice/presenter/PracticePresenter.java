package com.lolaspeak.lolaspeak.modules.practice.presenter;

import android.app.Activity;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes5.dex */
public class PracticePresenter implements PracticePresenterInput {
    private final WeakReference<PracticeActivityInput> activity;

    public PracticePresenter(WeakReference<PracticeActivityInput> weakReference) {
        this.activity = weakReference;
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentVideo(String str) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayVideo(str);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentFirstEpisodeLocalVideo() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayFirstEpisodeLocalVideo();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentPressToSpeakWizard(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayPressToSpeakWizard(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentSubtitlesSettingsWizard() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displaySubtitlesSettingsWizard();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentAlignedText(int i) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayAlignedText(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentFavoritesScreen(int i, String str, String str2, FavoritesWordsAddedSource favoritesWordsAddedSource, int i2, String str3, WordsCollectionKind wordsCollectionKind, int i3) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayFavoritesScreen(i, str, str2, favoritesWordsAddedSource, i2, str3, wordsCollectionKind, i3);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentFavoritesButton(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayFavoritesButton(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentActivityResult(int i) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayActivityResult(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentPracticeModeTooltip() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayPracticeModeTooltip();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentWordsCollectionSelector() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayWordsCollectionSelector();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void prepareAudioTracks(List<SegmentData> list) {
        if (this.activity.get() == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        int i = 0;
        for (SegmentData segmentData : list) {
            if (segmentData.getRecognition() && segmentData.getSubtitlesAudio() != null) {
                hashMap.put(Integer.valueOf(i), segmentData.getSubtitlesAudio());
            }
            i++;
        }
        this.activity.get().prepareAudioTracks(hashMap);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentCurrentProgress(int i) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayCurrentProgress(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentCurrentMode(PracticeMode practiceMode) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayMode(practiceMode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentCurrentModeLabel(PracticeMode practiceMode) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayModeLabel(practiceMode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentSubtitles(SubtitlesService.Subtitles subtitles) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displaySubtitles(subtitles);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentCurrentState(PracticeState practiceState, PracticeMode practiceMode) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayCurrentState(practiceState, practiceMode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentSegmentProgress(float f) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displaySegmentProgress(f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void seekVideoTo(int i) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().seekVideoTo(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentRecognitionPhrase(List<WordIndex> list, List<WordIndex> list2) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayRecognitionPhrase(list, list2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentSpeakAnimation(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displaySpeakAnimation(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentRateState(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayRateState(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void playAudio(int i) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().playAudio(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentAudioWave(int i) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayAudioWave(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void pauseAudio() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().pauseAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentAudioProgress(int i) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayAudioProgress(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentHiddenWords(List<WordIndex> list) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayHiddenWords(list);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentCloseMenu(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayCloseMenu(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentSettingMenu(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displaySettingMenu(z, z2, z3, z4);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void leaveEpisode() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().leaveEpisode();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentModesSetting(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayModesSetting(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void destroy() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().destroy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentShuffleMode(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayShuffleMode(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void congratulate() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().congratulate();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void backToEpisodeInfo() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().backToEpisodeInfo();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentRewardActivity(int i, String str, int i2, boolean z, boolean z2, int i3, int i4, String str2, int i5, int i6, int i7) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayRewardActivity(i, str, i2, z, z2, i3, i4, str2, i5, i6, i7);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentCounter(String str, boolean z) {
        String string;
        if (this.activity.get() == null) {
            return;
        }
        if (z) {
            string = ((Activity) this.activity.get()).getResources().getString(R.string.screen_episodes_countdown_oscar_title);
        } else {
            string = ((Activity) this.activity.get()).getResources().getString(R.string.screen_episodes_countdown_training_title);
        }
        this.activity.get().displayCounter(str, string);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentRepeat() {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().repeatEpisode();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentTextToSpeech(String str) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().textToSpeech(str);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentTextToSpeechEnabled(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().setTextToSpeechEnabled(Boolean.valueOf(z));
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentTooFastWizard(boolean z) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayTooFastWizard(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
    public void presentIssueReportModal(int i) {
        if (this.activity.get() == null) {
            return;
        }
        this.activity.get().displayIssueReportModal(i);
    }
}
