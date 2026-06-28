package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.IntonationPlayer;

/* loaded from: classes3.dex */
public final class ChatUserInputControlsViewBinding implements ViewBinding {
    public final ChatAnswerComponent chatAnswerComponent;
    public final ImageButton favoritesButton;
    public final FrameLayout freeAndGuidedSpeakingTextContainer;
    public final TextView freeAndGuidedSpeakingTextView;
    public final ConstraintLayout freeAndGuidedSpeakingUIContainer;
    public final ImageView freeSpeakingGrammarButton;
    public final FrameLayout grammarResultButton;
    public final TextView grammarResultTextView;
    public final ImageButton guidedSpeakingHintButton;
    public final TextView guidedSpeakingTargetTextView;
    public final TextView guidedSpeakingTranslationView;
    public final ConstraintLayout meaningGrammarResultContainer;
    public final FrameLayout meaningResultButton;
    public final TextView meaningResultTextView;
    public final ConstraintLayout phraseButtonsContainer;
    public final TextView phraseLevelTextView;
    public final LinearLayout phraseTextContainer;
    public final ConstraintLayout phraseUIContainer;
    public final ImageButton playAudioButton;
    public final ImageButton playSlowAudioButton;
    public final TextView recognitionModelText;
    public final ImageView replayUserAudioButton;
    private final ConstraintLayout rootView;
    public final IntonationPlayer sampleIntonationPlayer;
    public final ScalingAmplitudeCirclesView scalingAmplitudeCirclesView;
    public final PronunciationTranscriptionView transcriptionView;
    public final ImageButton translateButton;
    public final ChatTryAgainTooltipBinding tryAgainTooltip;
    public final Guideline userInputCenterGuideLine;
    public final MaterialCardView userInputControlsCardView;
    public final ConstraintLayout userInputControlsContainer;
    public final ChatUserInputHintBinding userInputHint;
    public final IntonationPlayer userIntonationPlayer;
    public final TextView userTextView;
    public final TextView userTranslationView;

    private ChatUserInputControlsViewBinding(ConstraintLayout constraintLayout, ChatAnswerComponent chatAnswerComponent, ImageButton imageButton, FrameLayout frameLayout, TextView textView, ConstraintLayout constraintLayout2, ImageView imageView, FrameLayout frameLayout2, TextView textView2, ImageButton imageButton2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout3, FrameLayout frameLayout3, TextView textView5, ConstraintLayout constraintLayout4, TextView textView6, LinearLayout linearLayout, ConstraintLayout constraintLayout5, ImageButton imageButton3, ImageButton imageButton4, TextView textView7, ImageView imageView2, IntonationPlayer intonationPlayer, ScalingAmplitudeCirclesView scalingAmplitudeCirclesView, PronunciationTranscriptionView pronunciationTranscriptionView, ImageButton imageButton5, ChatTryAgainTooltipBinding chatTryAgainTooltipBinding, Guideline guideline, MaterialCardView materialCardView, ConstraintLayout constraintLayout6, ChatUserInputHintBinding chatUserInputHintBinding, IntonationPlayer intonationPlayer2, TextView textView8, TextView textView9) {
        this.rootView = constraintLayout;
        this.chatAnswerComponent = chatAnswerComponent;
        this.favoritesButton = imageButton;
        this.freeAndGuidedSpeakingTextContainer = frameLayout;
        this.freeAndGuidedSpeakingTextView = textView;
        this.freeAndGuidedSpeakingUIContainer = constraintLayout2;
        this.freeSpeakingGrammarButton = imageView;
        this.grammarResultButton = frameLayout2;
        this.grammarResultTextView = textView2;
        this.guidedSpeakingHintButton = imageButton2;
        this.guidedSpeakingTargetTextView = textView3;
        this.guidedSpeakingTranslationView = textView4;
        this.meaningGrammarResultContainer = constraintLayout3;
        this.meaningResultButton = frameLayout3;
        this.meaningResultTextView = textView5;
        this.phraseButtonsContainer = constraintLayout4;
        this.phraseLevelTextView = textView6;
        this.phraseTextContainer = linearLayout;
        this.phraseUIContainer = constraintLayout5;
        this.playAudioButton = imageButton3;
        this.playSlowAudioButton = imageButton4;
        this.recognitionModelText = textView7;
        this.replayUserAudioButton = imageView2;
        this.sampleIntonationPlayer = intonationPlayer;
        this.scalingAmplitudeCirclesView = scalingAmplitudeCirclesView;
        this.transcriptionView = pronunciationTranscriptionView;
        this.translateButton = imageButton5;
        this.tryAgainTooltip = chatTryAgainTooltipBinding;
        this.userInputCenterGuideLine = guideline;
        this.userInputControlsCardView = materialCardView;
        this.userInputControlsContainer = constraintLayout6;
        this.userInputHint = chatUserInputHintBinding;
        this.userIntonationPlayer = intonationPlayer2;
        this.userTextView = textView8;
        this.userTranslationView = textView9;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ChatUserInputControlsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatUserInputControlsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_user_input_controls_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatUserInputControlsViewBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.chatAnswerComponent;
        ChatAnswerComponent chatAnswerComponent = (ChatAnswerComponent) ViewBindings.findChildViewById(view, i);
        if (chatAnswerComponent != null) {
            i = R.id.favoritesButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.freeAndGuidedSpeakingTextContainer;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.freeAndGuidedSpeakingTextView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.freeAndGuidedSpeakingUIContainer;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout != null) {
                            i = R.id.freeSpeakingGrammarButton;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.grammarResultButton;
                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout2 != null) {
                                    i = R.id.grammarResultTextView;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.guidedSpeakingHintButton;
                                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton2 != null) {
                                            i = R.id.guidedSpeakingTargetTextView;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.guidedSpeakingTranslationView;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.meaningGrammarResultContainer;
                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                    if (constraintLayout2 != null) {
                                                        i = R.id.meaningResultButton;
                                                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                        if (frameLayout3 != null) {
                                                            i = R.id.meaningResultTextView;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView5 != null) {
                                                                i = R.id.phraseButtonsContainer;
                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                if (constraintLayout3 != null) {
                                                                    i = R.id.phraseLevelTextView;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.phraseTextContainer;
                                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (linearLayout != null) {
                                                                            i = R.id.phraseUIContainer;
                                                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (constraintLayout4 != null) {
                                                                                i = R.id.playAudioButton;
                                                                                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                if (imageButton3 != null) {
                                                                                    i = R.id.playSlowAudioButton;
                                                                                    ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                    if (imageButton4 != null) {
                                                                                        i = R.id.recognitionModelText;
                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView7 != null) {
                                                                                            i = R.id.replayUserAudioButton;
                                                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                            if (imageView2 != null) {
                                                                                                i = R.id.sampleIntonationPlayer;
                                                                                                IntonationPlayer intonationPlayer = (IntonationPlayer) ViewBindings.findChildViewById(view, i);
                                                                                                if (intonationPlayer != null) {
                                                                                                    i = R.id.scalingAmplitudeCirclesView;
                                                                                                    ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = (ScalingAmplitudeCirclesView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (scalingAmplitudeCirclesView != null) {
                                                                                                        i = R.id.transcriptionView;
                                                                                                        PronunciationTranscriptionView pronunciationTranscriptionView = (PronunciationTranscriptionView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (pronunciationTranscriptionView != null) {
                                                                                                            i = R.id.translateButton;
                                                                                                            ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                            if (imageButton5 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.tryAgainTooltip))) != null) {
                                                                                                                ChatTryAgainTooltipBinding bind = ChatTryAgainTooltipBinding.bind(findChildViewById);
                                                                                                                i = R.id.userInputCenterGuideLine;
                                                                                                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                                                                                                if (guideline != null) {
                                                                                                                    i = R.id.userInputControlsCardView;
                                                                                                                    MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (materialCardView != null) {
                                                                                                                        i = R.id.userInputControlsContainer;
                                                                                                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (constraintLayout5 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.userInputHint))) != null) {
                                                                                                                            ChatUserInputHintBinding bind2 = ChatUserInputHintBinding.bind(findChildViewById2);
                                                                                                                            i = R.id.userIntonationPlayer;
                                                                                                                            IntonationPlayer intonationPlayer2 = (IntonationPlayer) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (intonationPlayer2 != null) {
                                                                                                                                i = R.id.userTextView;
                                                                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView8 != null) {
                                                                                                                                    i = R.id.userTranslationView;
                                                                                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView9 != null) {
                                                                                                                                        return new ChatUserInputControlsViewBinding((ConstraintLayout) view, chatAnswerComponent, imageButton, frameLayout, textView, constraintLayout, imageView, frameLayout2, textView2, imageButton2, textView3, textView4, constraintLayout2, frameLayout3, textView5, constraintLayout3, textView6, linearLayout, constraintLayout4, imageButton3, imageButton4, textView7, imageView2, intonationPlayer, scalingAmplitudeCirclesView, pronunciationTranscriptionView, imageButton5, bind, guideline, materialCardView, constraintLayout5, bind2, intonationPlayer2, textView8, textView9);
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
