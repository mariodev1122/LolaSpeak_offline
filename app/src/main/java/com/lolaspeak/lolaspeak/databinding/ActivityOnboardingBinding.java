package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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

/* loaded from: classes3.dex */
public final class ActivityOnboardingBinding implements ViewBinding {
    public final ArcProgress arcProgress;
    public final ImageButton closeButton;
    public final ImageView fire;
    public final LinearLayout loader;
    public final ImageButton mic;
    public final LottieAnimationView micAnimation;
    public final CardView micAnimationContainer;
    public final ConstraintLayout pressToSpeakWizard;
    public final LottieAnimationView pressToSpeakWizardAnimation;
    public final Guideline pressToSpeakWizardGuideLine;
    public final TextView pressToSpeakWizardText;
    public final ProgressBar progressHorizontal;
    public final FrameLayout recognitionProgressContainer;
    public final ImageButton rewindForward;
    private final ConstraintLayout rootView;
    public final TextView subtitle;
    public final VideoView videoView;
    public final TextView watchingReviewLabel;

    private ActivityOnboardingBinding(ConstraintLayout constraintLayout, ArcProgress arcProgress, ImageButton imageButton, ImageView imageView, LinearLayout linearLayout, ImageButton imageButton2, LottieAnimationView lottieAnimationView, CardView cardView, ConstraintLayout constraintLayout2, LottieAnimationView lottieAnimationView2, Guideline guideline, TextView textView, ProgressBar progressBar, FrameLayout frameLayout, ImageButton imageButton3, TextView textView2, VideoView videoView, TextView textView3) {
        this.rootView = constraintLayout;
        this.arcProgress = arcProgress;
        this.closeButton = imageButton;
        this.fire = imageView;
        this.loader = linearLayout;
        this.mic = imageButton2;
        this.micAnimation = lottieAnimationView;
        this.micAnimationContainer = cardView;
        this.pressToSpeakWizard = constraintLayout2;
        this.pressToSpeakWizardAnimation = lottieAnimationView2;
        this.pressToSpeakWizardGuideLine = guideline;
        this.pressToSpeakWizardText = textView;
        this.progressHorizontal = progressBar;
        this.recognitionProgressContainer = frameLayout;
        this.rewindForward = imageButton3;
        this.subtitle = textView2;
        this.videoView = videoView;
        this.watchingReviewLabel = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityOnboardingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityOnboardingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_onboarding, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityOnboardingBinding bind(View view) {
        int i = R.id.arcProgress;
        ArcProgress arcProgress = (ArcProgress) ViewBindings.findChildViewById(view, i);
        if (arcProgress != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.fire;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.loader;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.mic;
                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton2 != null) {
                            i = R.id.micAnimation;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                            if (lottieAnimationView != null) {
                                i = R.id.micAnimationContainer;
                                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                if (cardView != null) {
                                    i = R.id.pressToSpeakWizard;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (constraintLayout != null) {
                                        i = R.id.pressToSpeakWizardAnimation;
                                        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                        if (lottieAnimationView2 != null) {
                                            i = R.id.pressToSpeakWizardGuideLine;
                                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                            if (guideline != null) {
                                                i = R.id.pressToSpeakWizardText;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.progress_horizontal;
                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                    if (progressBar != null) {
                                                        i = R.id.recognitionProgressContainer;
                                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                        if (frameLayout != null) {
                                                            i = R.id.rewindForward;
                                                            ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                            if (imageButton3 != null) {
                                                                i = R.id.subtitle;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.videoView;
                                                                    VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i);
                                                                    if (videoView != null) {
                                                                        i = R.id.watchingReviewLabel;
                                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView3 != null) {
                                                                            return new ActivityOnboardingBinding((ConstraintLayout) view, arcProgress, imageButton, imageView, linearLayout, imageButton2, lottieAnimationView, cardView, constraintLayout, lottieAnimationView2, guideline, textView, progressBar, frameLayout, imageButton3, textView2, videoView, textView3);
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
