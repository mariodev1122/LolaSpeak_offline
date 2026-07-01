package com.lolaspeak.lolaspeak.modules.practice.services;

import android.graphics.Color;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.ActivityPracticeBinding;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;

/* loaded from: classes5.dex */
public class UIService implements UIServiceInput {
    private final ActivityPracticeBinding binding;
    private TitleState titleState = TitleState.HIDDEN;
    private TitleState translationState = TitleState.HIDDEN;
    private PracticeMode currentPracticeMode = PracticeMode.READ_SPEAK;
    private PracticeState currentPracticeState = PracticeState.PLAYING;
    private boolean nonePauseMode = false;
    private final int shuffleWidth = 0;
    private final int ANIMATION_DURATION = 300;

    public UIService(ActivityPracticeBinding activityPracticeBinding) {
        this.binding = activityPracticeBinding;
        applyModifiers();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.UIServiceInput
    public void setState(PracticeState practiceState) {
        if (this.currentPracticeState == practiceState) {
            return;
        }
        this.currentPracticeState = practiceState;
        applyModifiers();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.UIServiceInput
    public void setMode(PracticeMode practiceMode) {
        if (this.currentPracticeMode == practiceMode) {
            return;
        }
        this.currentPracticeMode = practiceMode;
        applyModifiers();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.UIServiceInput
    public void setNonePauseMode(boolean z) {
        if (this.nonePauseMode == z) {
            return;
        }
        this.nonePauseMode = z;
        applyModifiers();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.UIServiceInput
    public void setSubtitlesState(TitleState titleState, TitleState titleState2) {
        if (this.titleState == titleState && this.translationState == titleState2) {
            return;
        }
        this.titleState = titleState;
        this.translationState = titleState2;
        applyModifiers();
    }

    private void applyModifiers() {
        updateMic();
        updateTitles();
        updateFavoritesButton();
        updateAudioPlayInTitle();
        updateAudioWaveContainer();
        updateRecognitionProgressView();
        setRewindForwardState();
        updateModeLabel();
        updatePLayButton();
    }

    private void updatePLayButton() {
        if (this.currentPracticeState == PracticeState.PAUSED) {
            this.binding.playButton.setVisibility(0);
        } else {
            this.binding.playButton.setVisibility(8);
        }
    }

    private void updateModeLabel() {
        if (!this.nonePauseMode) {
            this.binding.modeLabel.setText(this.binding.modeLabel.getContext().getResources().getString(this.currentPracticeMode.getStringResource()).replaceAll("\n", ""));
        } else {
            this.binding.modeLabel.setVisibility(8);
        }
    }

    private void updateRecognitionProgressView() {
        if (this.currentPracticeState == PracticeState.RECOGNITION) {
            this.binding.recognitionProgressContainer.setVisibility(0);
            this.binding.micAnimationContainer.setVisibility(0);
        } else {
            this.binding.recognitionProgressContainer.setVisibility(4);
            this.binding.micAnimationContainer.setVisibility(4);
        }
    }

    private void updateAudioWaveContainer() {
        if (this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION && this.currentPracticeMode == PracticeMode.LISTEN_SPEAK) {
            this.binding.audioWaveContainer.setVisibility(0);
        } else {
            this.binding.audioWaveContainer.setVisibility(8);
        }
    }

    private void updateAudioPlayInTitle() {
        if (this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION && !this.nonePauseMode && this.currentPracticeMode != PracticeMode.LISTEN_SPEAK) {
            this.binding.playAudioButton.setVisibility(0);
            this.binding.playAudioButton.setEnabled(true);
            this.binding.subtitleView.setEnabled(true);
        } else {
            this.binding.playAudioButton.setVisibility(4);
            this.binding.playAudioButton.setEnabled(false);
            this.binding.subtitleView.setEnabled(false);
        }
    }

    private void updateTitles() {
        if (this.titleState == TitleState.HIDDEN || (this.currentPracticeMode == PracticeMode.LISTEN_SPEAK && this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION)) {
            this.binding.subtitleContainer.setVisibility(8);
        } else {
            this.binding.subtitleContainer.setVisibility(0);
            if (this.titleState == TitleState.USER) {
                this.binding.subtitleContainer.setBackgroundResource(R.drawable.subtitles_background_white);
                this.binding.subtitleView.setTextColor(Color.parseColor("#121212"));
            } else {
                this.binding.subtitleContainer.setBackgroundResource(R.drawable.subtitles_background_black);
                this.binding.subtitleView.setTextColor(Color.parseColor("#808080"));
            }
        }
        if (this.translationState == TitleState.HIDDEN) {
            this.binding.subtitleTranslation.setVisibility(8);
        } else {
            this.binding.subtitleTranslation.setVisibility(0);
        }
    }

    private void updateMic() {
        if (this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            this.binding.micButton.setVisibility(0);
            this.binding.micButton.setEnabled(true);
        } else {
            this.binding.micButton.setVisibility(8);
            this.binding.micButton.setEnabled(false);
        }
    }

    private void updateFavoritesButton() {
        if (this.titleState == TitleState.USER) {
            if (this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
                this.binding.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_black_24);
                this.binding.favoritesButton.setEnabled(true);
                return;
            } else {
                this.binding.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_gray_24);
                this.binding.favoritesButton.setEnabled(false);
                return;
            }
        }
        this.binding.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_white_24);
        this.binding.favoritesButton.setEnabled(true);
    }

    private void setRewindForwardState() {
        if (this.currentPracticeState == PracticeState.RECOGNITION || this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            this.binding.rewindForward.setEnabled(false);
        } else {
            this.binding.rewindForward.setEnabled(true);
        }
    }
}
