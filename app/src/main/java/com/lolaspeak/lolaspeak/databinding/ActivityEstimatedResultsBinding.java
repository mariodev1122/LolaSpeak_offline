package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityEstimatedResultsBinding implements ViewBinding {
    public final Button continueButton;
    public final TextView estimatedResultsHeader;
    public final View guideView;
    public final ImageButton prevButton;
    public final LottieAnimationView pulseAnimation;
    public final ViewPager2 resultsPager;
    private final EdgeToEdgeConstraintLayout rootView;
    public final TabLayout tabLayout;
    public final LottieAnimationView waveAnimation;

    private ActivityEstimatedResultsBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, Button button, TextView textView, View view, ImageButton imageButton, LottieAnimationView lottieAnimationView, ViewPager2 viewPager2, TabLayout tabLayout, LottieAnimationView lottieAnimationView2) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.continueButton = button;
        this.estimatedResultsHeader = textView;
        this.guideView = view;
        this.prevButton = imageButton;
        this.pulseAnimation = lottieAnimationView;
        this.resultsPager = viewPager2;
        this.tabLayout = tabLayout;
        this.waveAnimation = lottieAnimationView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityEstimatedResultsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityEstimatedResultsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_estimated_results, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityEstimatedResultsBinding bind(View view) {
        View findChildViewById;
        int i = R.id.continueButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.estimatedResultsHeader;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.guideView))) != null) {
                i = R.id.prevButton;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null) {
                    i = R.id.pulseAnimation;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                    if (lottieAnimationView != null) {
                        i = R.id.resultsPager;
                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                        if (viewPager2 != null) {
                            i = R.id.tabLayout;
                            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                            if (tabLayout != null) {
                                i = R.id.waveAnimation;
                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                if (lottieAnimationView2 != null) {
                                    return new ActivityEstimatedResultsBinding((EdgeToEdgeConstraintLayout) view, button, textView, findChildViewById, imageButton, lottieAnimationView, viewPager2, tabLayout, lottieAnimationView2);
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
