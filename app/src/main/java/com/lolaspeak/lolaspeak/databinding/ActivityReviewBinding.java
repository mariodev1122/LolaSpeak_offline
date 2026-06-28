package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ActivityReviewBinding implements ViewBinding {
    public final ImageButton backward;
    public final ImageButton closeButton;
    public final ImageButton forward;
    public final LinearLayout loader;
    public final ImageButton playAgainButton;
    public final LinearLayout playAgainContainer;
    public final ImageButton playButton;
    public final ProgressBar progressBar;
    public final TextView progressBarDescription;
    public final TextView progressBarLabel;
    public final LinearLayout progressContainer;
    public final LottieAnimationView progressLoaderAnimation;
    public final RelativeLayout progressLoaderContainer;
    private final ConstraintLayout rootView;
    public final SeekBar seekBar;
    public final ImageButton settingButton;
    public final TextView subtitle;
    public final TextView subtitleTranslation;
    public final TabLayout tabLayout;
    public final VideoView videoView;

    private ActivityReviewBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, LinearLayout linearLayout, ImageButton imageButton4, LinearLayout linearLayout2, ImageButton imageButton5, ProgressBar progressBar, TextView textView, TextView textView2, LinearLayout linearLayout3, LottieAnimationView lottieAnimationView, RelativeLayout relativeLayout, SeekBar seekBar, ImageButton imageButton6, TextView textView3, TextView textView4, TabLayout tabLayout, VideoView videoView) {
        this.rootView = constraintLayout;
        this.backward = imageButton;
        this.closeButton = imageButton2;
        this.forward = imageButton3;
        this.loader = linearLayout;
        this.playAgainButton = imageButton4;
        this.playAgainContainer = linearLayout2;
        this.playButton = imageButton5;
        this.progressBar = progressBar;
        this.progressBarDescription = textView;
        this.progressBarLabel = textView2;
        this.progressContainer = linearLayout3;
        this.progressLoaderAnimation = lottieAnimationView;
        this.progressLoaderContainer = relativeLayout;
        this.seekBar = seekBar;
        this.settingButton = imageButton6;
        this.subtitle = textView3;
        this.subtitleTranslation = textView4;
        this.tabLayout = tabLayout;
        this.videoView = videoView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityReviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityReviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_review, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityReviewBinding bind(View view) {
        int i = R.id.backward;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.closeButton;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton2 != null) {
                i = R.id.forward;
                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton3 != null) {
                    i = R.id.loader;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.playAgainButton;
                        ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton4 != null) {
                            i = R.id.playAgainContainer;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.playButton;
                                ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton5 != null) {
                                    i = R.id.progressBar;
                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                    if (progressBar != null) {
                                        i = R.id.progressBarDescription;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.progressBarLabel;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.progressContainer;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.progressLoaderAnimation;
                                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                    if (lottieAnimationView != null) {
                                                        i = R.id.progressLoaderContainer;
                                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                        if (relativeLayout != null) {
                                                            i = R.id.seekBar;
                                                            SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                                                            if (seekBar != null) {
                                                                i = R.id.settingButton;
                                                                ImageButton imageButton6 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton6 != null) {
                                                                    i = R.id.subtitle;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.subtitleTranslation;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.tabLayout;
                                                                            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (tabLayout != null) {
                                                                                i = R.id.videoView;
                                                                                VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i);
                                                                                if (videoView != null) {
                                                                                    return new ActivityReviewBinding((ConstraintLayout) view, imageButton, imageButton2, imageButton3, linearLayout, imageButton4, linearLayout2, imageButton5, progressBar, textView, textView2, linearLayout3, lottieAnimationView, relativeLayout, seekBar, imageButton6, textView3, textView4, tabLayout, videoView);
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
