package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ArcProgress;
import com.lolaspeak.lolaspeak.components.MultiProgressLine;
import com.lolaspeak.lolaspeak.components.WordClickableTextView;

/* loaded from: classes3.dex */
public final class ActivityTipsBinding implements ViewBinding {
    public final ArcProgress arcProgress;
    public final ImageButton closeButton;
    public final ConstraintLayout container;
    public final ImageView favoritesButton;
    public final ImageView fire;
    public final LinearLayout loader;
    public final ImageButton mic;
    public final LottieAnimationView micAnimation;
    public final CardView micAnimationContainer;
    public final NextVideoModalBinding nextVideoContainer;
    public final MultiProgressLine progressBar;
    public final ProgressBar progressBottom;
    public final ConstraintLayout progressBottomContainer;
    public final LinearLayout recognitionProgressContainer;
    public final ImageButton rewindBack;
    public final ImageButton rewindForward;
    private final ConstraintLayout rootView;
    public final ImageButton settingButton;
    public final TextView speedButton;
    public final WordClickableTextView subtitle;
    public final LinearLayout subtitleContainer;
    public final TextView subtitleTranslation;
    public final View subtitlesGuideLine;
    public final TextView titleLabel;
    public final SurfaceView videoSurfaceView;

    private ActivityTipsBinding(ConstraintLayout constraintLayout, ArcProgress arcProgress, ImageButton imageButton, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, ImageButton imageButton2, LottieAnimationView lottieAnimationView, CardView cardView, NextVideoModalBinding nextVideoModalBinding, MultiProgressLine multiProgressLine, ProgressBar progressBar, ConstraintLayout constraintLayout3, LinearLayout linearLayout2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, TextView textView, WordClickableTextView wordClickableTextView, LinearLayout linearLayout3, TextView textView2, View view, TextView textView3, SurfaceView surfaceView) {
        this.rootView = constraintLayout;
        this.arcProgress = arcProgress;
        this.closeButton = imageButton;
        this.container = constraintLayout2;
        this.favoritesButton = imageView;
        this.fire = imageView2;
        this.loader = linearLayout;
        this.mic = imageButton2;
        this.micAnimation = lottieAnimationView;
        this.micAnimationContainer = cardView;
        this.nextVideoContainer = nextVideoModalBinding;
        this.progressBar = multiProgressLine;
        this.progressBottom = progressBar;
        this.progressBottomContainer = constraintLayout3;
        this.recognitionProgressContainer = linearLayout2;
        this.rewindBack = imageButton3;
        this.rewindForward = imageButton4;
        this.settingButton = imageButton5;
        this.speedButton = textView;
        this.subtitle = wordClickableTextView;
        this.subtitleContainer = linearLayout3;
        this.subtitleTranslation = textView2;
        this.subtitlesGuideLine = view;
        this.titleLabel = textView3;
        this.videoSurfaceView = surfaceView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityTipsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTipsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_tips, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityTipsBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.arcProgress;
        ArcProgress arcProgress = (ArcProgress) ViewBindings.findChildViewById(view, i);
        if (arcProgress != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.favoritesButton;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.fire;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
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
                                    if (cardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.nextVideoContainer))) != null) {
                                        NextVideoModalBinding bind = NextVideoModalBinding.bind(findChildViewById);
                                        i = R.id.progressBar;
                                        MultiProgressLine multiProgressLine = (MultiProgressLine) ViewBindings.findChildViewById(view, i);
                                        if (multiProgressLine != null) {
                                            i = R.id.progressBottom;
                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                            if (progressBar != null) {
                                                i = R.id.progressBottomContainer;
                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                if (constraintLayout2 != null) {
                                                    i = R.id.recognitionProgressContainer;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.rewindBack;
                                                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton3 != null) {
                                                            i = R.id.rewindForward;
                                                            ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                            if (imageButton4 != null) {
                                                                i = R.id.settingButton;
                                                                ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton5 != null) {
                                                                    i = R.id.speedButton;
                                                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView != null) {
                                                                        i = R.id.subtitle;
                                                                        WordClickableTextView wordClickableTextView = (WordClickableTextView) ViewBindings.findChildViewById(view, i);
                                                                        if (wordClickableTextView != null) {
                                                                            i = R.id.subtitleContainer;
                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (linearLayout3 != null) {
                                                                                i = R.id.subtitleTranslation;
                                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView2 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.subtitlesGuideLine))) != null) {
                                                                                    i = R.id.titleLabel;
                                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView3 != null) {
                                                                                        i = R.id.videoSurfaceView;
                                                                                        SurfaceView surfaceView = (SurfaceView) ViewBindings.findChildViewById(view, i);
                                                                                        if (surfaceView != null) {
                                                                                            return new ActivityTipsBinding(constraintLayout, arcProgress, imageButton, constraintLayout, imageView, imageView2, linearLayout, imageButton2, lottieAnimationView, cardView, bind, multiProgressLine, progressBar, constraintLayout2, linearLayout2, imageButton3, imageButton4, imageButton5, textView, wordClickableTextView, linearLayout3, textView2, findChildViewById2, textView3, surfaceView);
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
