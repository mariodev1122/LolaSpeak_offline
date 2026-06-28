package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.asksira.loopingviewpager.LoopingViewPager;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class FirstLaunchPersonalizationViewBinding implements ViewBinding {
    public final ConstraintLayout controlsContainer;
    public final TextView creatingProgramTextView;
    public final TextView phaseTextView;
    public final LottieAnimationView progressAnimation;
    public final TextView progressPercentTextView;
    public final TextView progressTextView;
    public final LinearLayout reviewsContainer;
    public final TabLayout reviewsPageIndicator;
    public final LoopingViewPager reviewsPager;
    private final ConstraintLayout rootView;
    public final CardView topicCardView;
    public final LinearLayout topicContainer;
    public final ImageView topicImage;
    public final TextView topicTitle;
    public final SurfaceView videoSurfaceView;

    private FirstLaunchPersonalizationViewBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, LottieAnimationView lottieAnimationView, TextView textView3, TextView textView4, LinearLayout linearLayout, TabLayout tabLayout, LoopingViewPager loopingViewPager, CardView cardView, LinearLayout linearLayout2, ImageView imageView, TextView textView5, SurfaceView surfaceView) {
        this.rootView = constraintLayout;
        this.controlsContainer = constraintLayout2;
        this.creatingProgramTextView = textView;
        this.phaseTextView = textView2;
        this.progressAnimation = lottieAnimationView;
        this.progressPercentTextView = textView3;
        this.progressTextView = textView4;
        this.reviewsContainer = linearLayout;
        this.reviewsPageIndicator = tabLayout;
        this.reviewsPager = loopingViewPager;
        this.topicCardView = cardView;
        this.topicContainer = linearLayout2;
        this.topicImage = imageView;
        this.topicTitle = textView5;
        this.videoSurfaceView = surfaceView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FirstLaunchPersonalizationViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FirstLaunchPersonalizationViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.first_launch_personalization_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FirstLaunchPersonalizationViewBinding bind(View view) {
        int i = R.id.controlsContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.creatingProgramTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.phaseTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.progressAnimation;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                    if (lottieAnimationView != null) {
                        i = R.id.progressPercentTextView;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.progressTextView;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.reviewsContainer;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.reviewsPageIndicator;
                                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                                    if (tabLayout != null) {
                                        i = R.id.reviewsPager;
                                        LoopingViewPager loopingViewPager = (LoopingViewPager) ViewBindings.findChildViewById(view, i);
                                        if (loopingViewPager != null) {
                                            i = R.id.topicCardView;
                                            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                            if (cardView != null) {
                                                i = R.id.topicContainer;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout2 != null) {
                                                    i = R.id.topicImage;
                                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView != null) {
                                                        i = R.id.topicTitle;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            i = R.id.videoSurfaceView;
                                                            SurfaceView surfaceView = (SurfaceView) ViewBindings.findChildViewById(view, i);
                                                            if (surfaceView != null) {
                                                                return new FirstLaunchPersonalizationViewBinding((ConstraintLayout) view, constraintLayout, textView, textView2, lottieAnimationView, textView3, textView4, linearLayout, tabLayout, loopingViewPager, cardView, linearLayout2, imageView, textView5, surfaceView);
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
