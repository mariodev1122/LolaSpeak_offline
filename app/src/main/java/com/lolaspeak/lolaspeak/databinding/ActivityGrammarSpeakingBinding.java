package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent;

/* loaded from: classes3.dex */
public final class ActivityGrammarSpeakingBinding implements ViewBinding {
    public final LinearLayout answerContainer;
    public final TextView answerTextView;
    public final ConstraintLayout bottomPanelView;
    public final Space bottomPanelViewSpacer;
    public final ChatAnswerComponent chatAnswerComponent;
    public final ImageButton closeButton;
    public final Button continueButton;
    public final MaterialCardView continueView;
    public final ConstraintLayout continueViewControlsContainer;
    public final ImageView fire;
    public final TextView grammarButton;
    public final ConstraintLayout headerView;
    public final ImageButton hintButton;
    public final View hintSeparatorView;
    public final TextView hintTextView;
    public final ImageButton issueButton;
    public final LinearLayout loader;
    public final ImageView replayUserAudioButton;
    private final ConstraintLayout rootView;
    public final ScalingAmplitudeCirclesView scalingAmplitudeCirclesView;
    public final SegmentedProgressBar segmentedProgressBar;
    public final Button startOverButton;
    public final TextView taskPhraseTextView;
    public final RecyclerView taskRecyclerView;
    public final TextView taskTextView;
    public final TextView theoryButton;
    public final Guideline userInputCenterGuideLine;
    public final ConstraintLayout userInputControlsContainer;
    public final MaterialCardView userInputControlsView;

    private ActivityGrammarSpeakingBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, ConstraintLayout constraintLayout2, Space space, ChatAnswerComponent chatAnswerComponent, ImageButton imageButton, Button button, MaterialCardView materialCardView, ConstraintLayout constraintLayout3, ImageView imageView, TextView textView2, ConstraintLayout constraintLayout4, ImageButton imageButton2, View view, TextView textView3, ImageButton imageButton3, LinearLayout linearLayout2, ImageView imageView2, ScalingAmplitudeCirclesView scalingAmplitudeCirclesView, SegmentedProgressBar segmentedProgressBar, Button button2, TextView textView4, RecyclerView recyclerView, TextView textView5, TextView textView6, Guideline guideline, ConstraintLayout constraintLayout5, MaterialCardView materialCardView2) {
        this.rootView = constraintLayout;
        this.answerContainer = linearLayout;
        this.answerTextView = textView;
        this.bottomPanelView = constraintLayout2;
        this.bottomPanelViewSpacer = space;
        this.chatAnswerComponent = chatAnswerComponent;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.continueView = materialCardView;
        this.continueViewControlsContainer = constraintLayout3;
        this.fire = imageView;
        this.grammarButton = textView2;
        this.headerView = constraintLayout4;
        this.hintButton = imageButton2;
        this.hintSeparatorView = view;
        this.hintTextView = textView3;
        this.issueButton = imageButton3;
        this.loader = linearLayout2;
        this.replayUserAudioButton = imageView2;
        this.scalingAmplitudeCirclesView = scalingAmplitudeCirclesView;
        this.segmentedProgressBar = segmentedProgressBar;
        this.startOverButton = button2;
        this.taskPhraseTextView = textView4;
        this.taskRecyclerView = recyclerView;
        this.taskTextView = textView5;
        this.theoryButton = textView6;
        this.userInputCenterGuideLine = guideline;
        this.userInputControlsContainer = constraintLayout5;
        this.userInputControlsView = materialCardView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityGrammarSpeakingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGrammarSpeakingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_grammar_speaking, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityGrammarSpeakingBinding bind(View view) {
        View findChildViewById;
        int i = R.id.answerContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.answerTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.bottomPanelView;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.bottomPanelViewSpacer;
                    Space space = (Space) ViewBindings.findChildViewById(view, i);
                    if (space != null) {
                        i = R.id.chatAnswerComponent;
                        ChatAnswerComponent chatAnswerComponent = (ChatAnswerComponent) ViewBindings.findChildViewById(view, i);
                        if (chatAnswerComponent != null) {
                            i = R.id.closeButton;
                            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton != null) {
                                i = R.id.continueButton;
                                Button button = (Button) ViewBindings.findChildViewById(view, i);
                                if (button != null) {
                                    i = R.id.continueView;
                                    MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, i);
                                    if (materialCardView != null) {
                                        i = R.id.continueViewControlsContainer;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout2 != null) {
                                            i = R.id.fire;
                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView != null) {
                                                i = R.id.grammarButton;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView2 != null) {
                                                    i = R.id.headerView;
                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                    if (constraintLayout3 != null) {
                                                        i = R.id.hintButton;
                                                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.hintSeparatorView))) != null) {
                                                            i = R.id.hintTextView;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView3 != null) {
                                                                i = R.id.issueButton;
                                                                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton3 != null) {
                                                                    i = R.id.loader;
                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout2 != null) {
                                                                        i = R.id.replayUserAudioButton;
                                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                        if (imageView2 != null) {
                                                                            i = R.id.scalingAmplitudeCirclesView;
                                                                            ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = (ScalingAmplitudeCirclesView) ViewBindings.findChildViewById(view, i);
                                                                            if (scalingAmplitudeCirclesView != null) {
                                                                                i = R.id.segmentedProgressBar;
                                                                                SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                if (segmentedProgressBar != null) {
                                                                                    i = R.id.startOverButton;
                                                                                    Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                    if (button2 != null) {
                                                                                        i = R.id.taskPhraseTextView;
                                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView4 != null) {
                                                                                            i = R.id.taskRecyclerView;
                                                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                                            if (recyclerView != null) {
                                                                                                i = R.id.taskTextView;
                                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView5 != null) {
                                                                                                    i = R.id.theoryButton;
                                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView6 != null) {
                                                                                                        i = R.id.userInputCenterGuideLine;
                                                                                                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                                                                                        if (guideline != null) {
                                                                                                            i = R.id.userInputControlsContainer;
                                                                                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (constraintLayout4 != null) {
                                                                                                                i = R.id.userInputControlsView;
                                                                                                                MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (materialCardView2 != null) {
                                                                                                                    return new ActivityGrammarSpeakingBinding((ConstraintLayout) view, linearLayout, textView, constraintLayout, space, chatAnswerComponent, imageButton, button, materialCardView, constraintLayout2, imageView, textView2, constraintLayout3, imageButton2, findChildViewById, textView3, imageButton3, linearLayout2, imageView2, scalingAmplitudeCirclesView, segmentedProgressBar, button2, textView4, recyclerView, textView5, textView6, guideline, constraintLayout4, materialCardView2);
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
