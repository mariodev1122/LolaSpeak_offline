package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;

/* loaded from: classes3.dex */
public final class ActivityPronunciationBinding implements ViewBinding {
    public final TextView advancedDifficultyView;
    public final ConstraintLayout bottomButtonsContainer;
    public final Guideline bottomButtonsGuideLine;
    public final Guideline centerGuideLine;
    public final ImageButton closeButton;
    public final LottieAnimationView congratulationAnimation;
    public final ImageButton detailsButton;
    public final ImageButton issueButton;
    public final LinearLayout loader;
    public final LottieAnimationView micAnimation;
    public final FrameLayout nextButton;
    public final TextView nextButtonText;
    public final ViewPager2 phrasePager;
    public final FrameLayout prevButton;
    public final ImageButton recordButton;
    public final FrameLayout recordButtonContainer;
    public final ProgressBar recordButtonProgress;
    public final TextView regularDifficultyView;
    public final ImageButton replayButtonPlay;
    public final ImageButton replayButtonStop;
    private final ConstraintLayout rootView;
    public final ScalingAmplitudeCirclesView scalingAmplitudeCirclesView;
    public final SegmentedProgressBar segmentedProgressBar;
    public final EdgeToEdgeConstraintLayout tooDifficultWizard;
    public final TextView wizardButton;
    public final ImageButton wizardClose;
    public final LinearLayout wizardTextContainer;
    public final View wordsSpeakItemGradient;

    private ActivityPronunciationBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, Guideline guideline, Guideline guideline2, ImageButton imageButton, LottieAnimationView lottieAnimationView, ImageButton imageButton2, ImageButton imageButton3, LinearLayout linearLayout, LottieAnimationView lottieAnimationView2, FrameLayout frameLayout, TextView textView2, ViewPager2 viewPager2, FrameLayout frameLayout2, ImageButton imageButton4, FrameLayout frameLayout3, ProgressBar progressBar, TextView textView3, ImageButton imageButton5, ImageButton imageButton6, ScalingAmplitudeCirclesView scalingAmplitudeCirclesView, SegmentedProgressBar segmentedProgressBar, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, TextView textView4, ImageButton imageButton7, LinearLayout linearLayout2, View view) {
        this.rootView = constraintLayout;
        this.advancedDifficultyView = textView;
        this.bottomButtonsContainer = constraintLayout2;
        this.bottomButtonsGuideLine = guideline;
        this.centerGuideLine = guideline2;
        this.closeButton = imageButton;
        this.congratulationAnimation = lottieAnimationView;
        this.detailsButton = imageButton2;
        this.issueButton = imageButton3;
        this.loader = linearLayout;
        this.micAnimation = lottieAnimationView2;
        this.nextButton = frameLayout;
        this.nextButtonText = textView2;
        this.phrasePager = viewPager2;
        this.prevButton = frameLayout2;
        this.recordButton = imageButton4;
        this.recordButtonContainer = frameLayout3;
        this.recordButtonProgress = progressBar;
        this.regularDifficultyView = textView3;
        this.replayButtonPlay = imageButton5;
        this.replayButtonStop = imageButton6;
        this.scalingAmplitudeCirclesView = scalingAmplitudeCirclesView;
        this.segmentedProgressBar = segmentedProgressBar;
        this.tooDifficultWizard = edgeToEdgeConstraintLayout;
        this.wizardButton = textView4;
        this.wizardClose = imageButton7;
        this.wizardTextContainer = linearLayout2;
        this.wordsSpeakItemGradient = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityPronunciationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityPronunciationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_pronunciation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityPronunciationBinding bind(View view) {
        View findChildViewById;
        int i = R.id.advancedDifficultyView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.bottomButtonsContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.bottomButtonsGuideLine;
                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                if (guideline != null) {
                    i = R.id.centerGuideLine;
                    Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                    if (guideline2 != null) {
                        i = R.id.closeButton;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton != null) {
                            i = R.id.congratulationAnimation;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                            if (lottieAnimationView != null) {
                                i = R.id.detailsButton;
                                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton2 != null) {
                                    i = R.id.issueButton;
                                    ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton3 != null) {
                                        i = R.id.loader;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.micAnimation;
                                            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                            if (lottieAnimationView2 != null) {
                                                i = R.id.nextButton;
                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                if (frameLayout != null) {
                                                    i = R.id.nextButtonText;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.phrasePager;
                                                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                                                        if (viewPager2 != null) {
                                                            i = R.id.prevButton;
                                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                            if (frameLayout2 != null) {
                                                                i = R.id.recordButton;
                                                                ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton4 != null) {
                                                                    i = R.id.recordButtonContainer;
                                                                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (frameLayout3 != null) {
                                                                        i = R.id.recordButtonProgress;
                                                                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                                        if (progressBar != null) {
                                                                            i = R.id.regularDifficultyView;
                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView3 != null) {
                                                                                i = R.id.replayButtonPlay;
                                                                                ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                if (imageButton5 != null) {
                                                                                    i = R.id.replayButtonStop;
                                                                                    ImageButton imageButton6 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                    if (imageButton6 != null) {
                                                                                        i = R.id.scalingAmplitudeCirclesView;
                                                                                        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = (ScalingAmplitudeCirclesView) ViewBindings.findChildViewById(view, i);
                                                                                        if (scalingAmplitudeCirclesView != null) {
                                                                                            i = R.id.segmentedProgressBar;
                                                                                            SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                            if (segmentedProgressBar != null) {
                                                                                                i = R.id.tooDifficultWizard;
                                                                                                EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (edgeToEdgeConstraintLayout != null) {
                                                                                                    i = R.id.wizardButton;
                                                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView4 != null) {
                                                                                                        i = R.id.wizardClose;
                                                                                                        ImageButton imageButton7 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                        if (imageButton7 != null) {
                                                                                                            i = R.id.wizardTextContainer;
                                                                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (linearLayout2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wordsSpeakItemGradient))) != null) {
                                                                                                                return new ActivityPronunciationBinding((ConstraintLayout) view, textView, constraintLayout, guideline, guideline2, imageButton, lottieAnimationView, imageButton2, imageButton3, linearLayout, lottieAnimationView2, frameLayout, textView2, viewPager2, frameLayout2, imageButton4, frameLayout3, progressBar, textView3, imageButton5, imageButton6, scalingAmplitudeCirclesView, segmentedProgressBar, edgeToEdgeConstraintLayout, textView4, imageButton7, linearLayout2, findChildViewById);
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
