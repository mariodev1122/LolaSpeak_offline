package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;

/* loaded from: classes3.dex */
public final class WordsSpeakPracticeItemBinding implements ViewBinding {
    public final TextView answerTextView;
    public final Button cantSpeakButton;
    public final LottieAnimationView micAnimation;
    public final NativeSpeakerPlayer nativeSpeakerPlayer;
    public final ImageButton recordButton;
    public final FrameLayout recordButtonContainer;
    public final ProgressBar recordButtonProgress;
    public final TextView resultTextView;
    private final ConstraintLayout rootView;
    public final ScalingAmplitudeCirclesView scalingAmplitudeCirclesView;
    public final TextView tapToSpeakText;
    public final TextView taskDescriptionTextView;
    public final ImageButton translateButton;
    public final TextView translationTextView;
    public final ImageButton userAudioButton;
    public final View wordBottomLine;
    public final TextView wordTextView;
    public final ImageView wordsSpeakItemGradient;

    private WordsSpeakPracticeItemBinding(ConstraintLayout constraintLayout, TextView textView, Button button, LottieAnimationView lottieAnimationView, NativeSpeakerPlayer nativeSpeakerPlayer, ImageButton imageButton, FrameLayout frameLayout, ProgressBar progressBar, TextView textView2, ScalingAmplitudeCirclesView scalingAmplitudeCirclesView, TextView textView3, TextView textView4, ImageButton imageButton2, TextView textView5, ImageButton imageButton3, View view, TextView textView6, ImageView imageView) {
        this.rootView = constraintLayout;
        this.answerTextView = textView;
        this.cantSpeakButton = button;
        this.micAnimation = lottieAnimationView;
        this.nativeSpeakerPlayer = nativeSpeakerPlayer;
        this.recordButton = imageButton;
        this.recordButtonContainer = frameLayout;
        this.recordButtonProgress = progressBar;
        this.resultTextView = textView2;
        this.scalingAmplitudeCirclesView = scalingAmplitudeCirclesView;
        this.tapToSpeakText = textView3;
        this.taskDescriptionTextView = textView4;
        this.translateButton = imageButton2;
        this.translationTextView = textView5;
        this.userAudioButton = imageButton3;
        this.wordBottomLine = view;
        this.wordTextView = textView6;
        this.wordsSpeakItemGradient = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsSpeakPracticeItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsSpeakPracticeItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_speak_practice_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsSpeakPracticeItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.answerTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.cantSpeakButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.micAnimation;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                if (lottieAnimationView != null) {
                    i = R.id.nativeSpeakerPlayer;
                    NativeSpeakerPlayer nativeSpeakerPlayer = (NativeSpeakerPlayer) ViewBindings.findChildViewById(view, i);
                    if (nativeSpeakerPlayer != null) {
                        i = R.id.recordButton;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton != null) {
                            i = R.id.recordButtonContainer;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.recordButtonProgress;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                if (progressBar != null) {
                                    i = R.id.resultTextView;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.scalingAmplitudeCirclesView;
                                        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = (ScalingAmplitudeCirclesView) ViewBindings.findChildViewById(view, i);
                                        if (scalingAmplitudeCirclesView != null) {
                                            i = R.id.tapToSpeakText;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.taskDescriptionTextView;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.translateButton;
                                                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                    if (imageButton2 != null) {
                                                        i = R.id.translationTextView;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            i = R.id.userAudioButton;
                                                            ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                            if (imageButton3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wordBottomLine))) != null) {
                                                                i = R.id.wordTextView;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.wordsSpeakItemGradient;
                                                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                    if (imageView != null) {
                                                                        return new WordsSpeakPracticeItemBinding((ConstraintLayout) view, textView, button, lottieAnimationView, nativeSpeakerPlayer, imageButton, frameLayout, progressBar, textView2, scalingAmplitudeCirclesView, textView3, textView4, imageButton2, textView5, imageButton3, findChildViewById, textView6, imageView);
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
