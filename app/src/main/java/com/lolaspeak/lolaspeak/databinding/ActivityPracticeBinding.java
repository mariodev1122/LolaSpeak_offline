package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ArcProgress;
import com.lolaspeak.lolaspeak.components.ModeChooserComponent;
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent;
import com.lolaspeak.lolaspeak.components.WordClickableTextView;
import rm.com.audiowave.AudioWaveView;

/* loaded from: classes3.dex */
public final class ActivityPracticeBinding implements ViewBinding {
    public final ArcProgress arcProgress;
    public final ImageButton audioWaveButton;
    public final LinearLayout audioWaveContainer;
    public final AudioWaveView audioWaveIndicator;
    public final LottieAnimationView audioWavePlayAnimation;
    public final ImageButton closeButton;
    public final PracticeCounterComponent counter;
    public final ImageView favoritesButton;
    public final ImageView fire;
    public final ProgressBar linearProgressBar;
    public final LottieAnimationView micAnimation;
    public final CardView micAnimationContainer;
    public final ImageButton micButton;
    public final Guideline middleGuideLine;
    public final ModeChooserComponent modeChooser;
    public final ImageButton modeChooserButton;
    public final TextView modeLabel;
    public final LottieAnimationView playAudioButton;
    public final View playButton;
    public final ConstraintLayout pressToSpeakWizard;
    public final LottieAnimationView pressToSpeakWizardAnimation;
    public final TextView pressToSpeakWizardText;
    public final LinearLayout recognitionProgressContainer;
    public final ImageButton rewindBack;
    public final ImageButton rewindForward;
    private final ConstraintLayout rootView;
    public final ImageButton settingButton;
    public final ImageButton speedButton;
    public final LinearLayout subtitleContainer;
    public final TextView subtitleTranslation;
    public final WordClickableTextView subtitleView;
    public final LottieAnimationView subtitlesSettingsWizardAnimation;
    public final TextView subtitlesSettingsWizardText;
    public final ConstraintLayout tooFastWizard;
    public final VideoView videoView;
    public final ImageButton wizardClose;
    public final ImageButton wizardSpeed;
    public final LinearLayout wizardTextContainer;

    private ActivityPracticeBinding(ConstraintLayout constraintLayout, ArcProgress arcProgress, ImageButton imageButton, LinearLayout linearLayout, AudioWaveView audioWaveView, LottieAnimationView lottieAnimationView, ImageButton imageButton2, PracticeCounterComponent practiceCounterComponent, ImageView imageView, ImageView imageView2, ProgressBar progressBar, LottieAnimationView lottieAnimationView2, CardView cardView, ImageButton imageButton3, Guideline guideline, ModeChooserComponent modeChooserComponent, ImageButton imageButton4, TextView textView, LottieAnimationView lottieAnimationView3, View view, ConstraintLayout constraintLayout2, LottieAnimationView lottieAnimationView4, TextView textView2, LinearLayout linearLayout2, ImageButton imageButton5, ImageButton imageButton6, ImageButton imageButton7, ImageButton imageButton8, LinearLayout linearLayout3, TextView textView3, WordClickableTextView wordClickableTextView, LottieAnimationView lottieAnimationView5, TextView textView4, ConstraintLayout constraintLayout3, VideoView videoView, ImageButton imageButton9, ImageButton imageButton10, LinearLayout linearLayout4) {
        this.rootView = constraintLayout;
        this.arcProgress = arcProgress;
        this.audioWaveButton = imageButton;
        this.audioWaveContainer = linearLayout;
        this.audioWaveIndicator = audioWaveView;
        this.audioWavePlayAnimation = lottieAnimationView;
        this.closeButton = imageButton2;
        this.counter = practiceCounterComponent;
        this.favoritesButton = imageView;
        this.fire = imageView2;
        this.linearProgressBar = progressBar;
        this.micAnimation = lottieAnimationView2;
        this.micAnimationContainer = cardView;
        this.micButton = imageButton3;
        this.middleGuideLine = guideline;
        this.modeChooser = modeChooserComponent;
        this.modeChooserButton = imageButton4;
        this.modeLabel = textView;
        this.playAudioButton = lottieAnimationView3;
        this.playButton = view;
        this.pressToSpeakWizard = constraintLayout2;
        this.pressToSpeakWizardAnimation = lottieAnimationView4;
        this.pressToSpeakWizardText = textView2;
        this.recognitionProgressContainer = linearLayout2;
        this.rewindBack = imageButton5;
        this.rewindForward = imageButton6;
        this.settingButton = imageButton7;
        this.speedButton = imageButton8;
        this.subtitleContainer = linearLayout3;
        this.subtitleTranslation = textView3;
        this.subtitleView = wordClickableTextView;
        this.subtitlesSettingsWizardAnimation = lottieAnimationView5;
        this.subtitlesSettingsWizardText = textView4;
        this.tooFastWizard = constraintLayout3;
        this.videoView = videoView;
        this.wizardClose = imageButton9;
        this.wizardSpeed = imageButton10;
        this.wizardTextContainer = linearLayout4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityPracticeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityPracticeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_practice, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityPracticeBinding bind(View view) {
        View findChildViewById;
        int i = R.id.arcProgress;
        ArcProgress arcProgress = (ArcProgress) ViewBindings.findChildViewById(view, i);
        if (arcProgress != null) {
            i = R.id.audioWaveButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.audioWaveContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.audioWaveIndicator;
                    AudioWaveView audioWaveView = (AudioWaveView) ViewBindings.findChildViewById(view, i);
                    if (audioWaveView != null) {
                        i = R.id.audioWavePlayAnimation;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                        if (lottieAnimationView != null) {
                            i = R.id.closeButton;
                            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton2 != null) {
                                i = R.id.counter;
                                PracticeCounterComponent practiceCounterComponent = (PracticeCounterComponent) ViewBindings.findChildViewById(view, i);
                                if (practiceCounterComponent != null) {
                                    i = R.id.favoritesButton;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.fire;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            i = R.id.linearProgressBar;
                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                            if (progressBar != null) {
                                                i = R.id.micAnimation;
                                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                if (lottieAnimationView2 != null) {
                                                    i = R.id.micAnimationContainer;
                                                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                                    if (cardView != null) {
                                                        i = R.id.micButton;
                                                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton3 != null) {
                                                            i = R.id.middleGuideLine;
                                                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                                            if (guideline != null) {
                                                                i = R.id.modeChooser;
                                                                ModeChooserComponent modeChooserComponent = (ModeChooserComponent) ViewBindings.findChildViewById(view, i);
                                                                if (modeChooserComponent != null) {
                                                                    i = R.id.modeChooserButton;
                                                                    ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                    if (imageButton4 != null) {
                                                                        i = R.id.modeLabel;
                                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView != null) {
                                                                            i = R.id.playAudioButton;
                                                                            LottieAnimationView lottieAnimationView3 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                                            if (lottieAnimationView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.playButton))) != null) {
                                                                                i = R.id.pressToSpeakWizard;
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                if (constraintLayout != null) {
                                                                                    i = R.id.pressToSpeakWizardAnimation;
                                                                                    LottieAnimationView lottieAnimationView4 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                                                    if (lottieAnimationView4 != null) {
                                                                                        i = R.id.pressToSpeakWizardText;
                                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView2 != null) {
                                                                                            i = R.id.recognitionProgressContainer;
                                                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (linearLayout2 != null) {
                                                                                                i = R.id.rewindBack;
                                                                                                ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                if (imageButton5 != null) {
                                                                                                    i = R.id.rewindForward;
                                                                                                    ImageButton imageButton6 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                    if (imageButton6 != null) {
                                                                                                        i = R.id.settingButton;
                                                                                                        ImageButton imageButton7 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                        if (imageButton7 != null) {
                                                                                                            i = R.id.speedButton;
                                                                                                            ImageButton imageButton8 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                            if (imageButton8 != null) {
                                                                                                                i = R.id.subtitleContainer;
                                                                                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                if (linearLayout3 != null) {
                                                                                                                    i = R.id.subtitleTranslation;
                                                                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView3 != null) {
                                                                                                                        i = R.id.subtitleView;
                                                                                                                        WordClickableTextView wordClickableTextView = (WordClickableTextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (wordClickableTextView != null) {
                                                                                                                            i = R.id.subtitlesSettingsWizardAnimation;
                                                                                                                            LottieAnimationView lottieAnimationView5 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (lottieAnimationView5 != null) {
                                                                                                                                i = R.id.subtitlesSettingsWizardText;
                                                                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView4 != null) {
                                                                                                                                    i = R.id.tooFastWizard;
                                                                                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (constraintLayout2 != null) {
                                                                                                                                        i = R.id.videoView;
                                                                                                                                        VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (videoView != null) {
                                                                                                                                            i = R.id.wizardClose;
                                                                                                                                            ImageButton imageButton9 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (imageButton9 != null) {
                                                                                                                                                i = R.id.wizardSpeed;
                                                                                                                                                ImageButton imageButton10 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (imageButton10 != null) {
                                                                                                                                                    i = R.id.wizardTextContainer;
                                                                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (linearLayout4 != null) {
                                                                                                                                                        return new ActivityPracticeBinding((ConstraintLayout) view, arcProgress, imageButton, linearLayout, audioWaveView, lottieAnimationView, imageButton2, practiceCounterComponent, imageView, imageView2, progressBar, lottieAnimationView2, cardView, imageButton3, guideline, modeChooserComponent, imageButton4, textView, lottieAnimationView3, findChildViewById, constraintLayout, lottieAnimationView4, textView2, linearLayout2, imageButton5, imageButton6, imageButton7, imageButton8, linearLayout3, textView3, wordClickableTextView, lottieAnimationView5, textView4, constraintLayout2, videoView, imageButton9, imageButton10, linearLayout4);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
