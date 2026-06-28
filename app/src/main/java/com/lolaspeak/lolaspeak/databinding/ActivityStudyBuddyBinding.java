package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeImageView;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;

/* loaded from: classes3.dex */
public final class ActivityStudyBuddyBinding implements ViewBinding {
    public final ScalingAmplitudeCirclesView answerAmplitudeView;
    public final TextView answerTextView;
    public final ImageButton closeButton;
    public final TextView favoritesButton;
    public final ImageButton issueButton;
    public final FrameLayout loader;
    public final TextView messageTextView;
    public final View micCircleView;
    public final ImageView micView;
    public final TextView mistakeButton;
    public final ImageButton pauseButton;
    public final ImageButton playHintButton;
    public final ImageView resultImage;
    public final ImageButton resumeButton;
    private final ConstraintLayout rootView;
    public final SegmentedProgressBar segmentedProgressBar;
    public final ImageButton showHintButton;
    public final TextView skipButton;
    public final ScalingAmplitudeImageView taskAmplitudeView;
    public final TextView taskTextView;
    public final TextView titleLabel;

    private ActivityStudyBuddyBinding(ConstraintLayout constraintLayout, ScalingAmplitudeCirclesView scalingAmplitudeCirclesView, TextView textView, ImageButton imageButton, TextView textView2, ImageButton imageButton2, FrameLayout frameLayout, TextView textView3, View view, ImageView imageView, TextView textView4, ImageButton imageButton3, ImageButton imageButton4, ImageView imageView2, ImageButton imageButton5, SegmentedProgressBar segmentedProgressBar, ImageButton imageButton6, TextView textView5, ScalingAmplitudeImageView scalingAmplitudeImageView, TextView textView6, TextView textView7) {
        this.rootView = constraintLayout;
        this.answerAmplitudeView = scalingAmplitudeCirclesView;
        this.answerTextView = textView;
        this.closeButton = imageButton;
        this.favoritesButton = textView2;
        this.issueButton = imageButton2;
        this.loader = frameLayout;
        this.messageTextView = textView3;
        this.micCircleView = view;
        this.micView = imageView;
        this.mistakeButton = textView4;
        this.pauseButton = imageButton3;
        this.playHintButton = imageButton4;
        this.resultImage = imageView2;
        this.resumeButton = imageButton5;
        this.segmentedProgressBar = segmentedProgressBar;
        this.showHintButton = imageButton6;
        this.skipButton = textView5;
        this.taskAmplitudeView = scalingAmplitudeImageView;
        this.taskTextView = textView6;
        this.titleLabel = textView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityStudyBuddyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityStudyBuddyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_study_buddy, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityStudyBuddyBinding bind(View view) {
        View findChildViewById;
        int i = R.id.answerAmplitudeView;
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = (ScalingAmplitudeCirclesView) ViewBindings.findChildViewById(view, i);
        if (scalingAmplitudeCirclesView != null) {
            i = R.id.answerTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.closeButton;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null) {
                    i = R.id.favoritesButton;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.issueButton;
                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton2 != null) {
                            i = R.id.loader;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.messageTextView;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.micCircleView))) != null) {
                                    i = R.id.micView;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.mistakeButton;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.pauseButton;
                                            ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton3 != null) {
                                                i = R.id.playHintButton;
                                                ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                if (imageButton4 != null) {
                                                    i = R.id.resultImage;
                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView2 != null) {
                                                        i = R.id.resumeButton;
                                                        ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton5 != null) {
                                                            i = R.id.segmentedProgressBar;
                                                            SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                                                            if (segmentedProgressBar != null) {
                                                                i = R.id.showHintButton;
                                                                ImageButton imageButton6 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton6 != null) {
                                                                    i = R.id.skipButton;
                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView5 != null) {
                                                                        i = R.id.taskAmplitudeView;
                                                                        ScalingAmplitudeImageView scalingAmplitudeImageView = (ScalingAmplitudeImageView) ViewBindings.findChildViewById(view, i);
                                                                        if (scalingAmplitudeImageView != null) {
                                                                            i = R.id.taskTextView;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView6 != null) {
                                                                                i = R.id.titleLabel;
                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView7 != null) {
                                                                                    return new ActivityStudyBuddyBinding((ConstraintLayout) view, scalingAmplitudeCirclesView, textView, imageButton, textView2, imageButton2, frameLayout, textView3, findChildViewById, imageView, textView4, imageButton3, imageButton4, imageView2, imageButton5, segmentedProgressBar, imageButton6, textView5, scalingAmplitudeImageView, textView6, textView7);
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
