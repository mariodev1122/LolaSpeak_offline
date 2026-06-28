package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.asksira.loopingviewpager.LoopingViewPager;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ActivityGetStartedBinding implements ViewBinding {
    public final TabLayout achievementsPageIndicator;
    public final LoopingViewPager achievementsPager;
    public final SurfaceView backgroundVideoSurfaceView;
    public final ImageView bottomGradient;
    public final ImageView centerGradient;
    public final ImageButton closeButton;
    public final Button getStartedButton;
    public final LinearLayout haveAccountButton;
    public final FrameLayout loader;
    private final ConstraintLayout rootView;

    private ActivityGetStartedBinding(ConstraintLayout constraintLayout, TabLayout tabLayout, LoopingViewPager loopingViewPager, SurfaceView surfaceView, ImageView imageView, ImageView imageView2, ImageButton imageButton, Button button, LinearLayout linearLayout, FrameLayout frameLayout) {
        this.rootView = constraintLayout;
        this.achievementsPageIndicator = tabLayout;
        this.achievementsPager = loopingViewPager;
        this.backgroundVideoSurfaceView = surfaceView;
        this.bottomGradient = imageView;
        this.centerGradient = imageView2;
        this.closeButton = imageButton;
        this.getStartedButton = button;
        this.haveAccountButton = linearLayout;
        this.loader = frameLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityGetStartedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGetStartedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_get_started, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityGetStartedBinding bind(View view) {
        int i = R.id.achievementsPageIndicator;
        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
        if (tabLayout != null) {
            i = R.id.achievementsPager;
            LoopingViewPager loopingViewPager = (LoopingViewPager) ViewBindings.findChildViewById(view, i);
            if (loopingViewPager != null) {
                i = R.id.backgroundVideoSurfaceView;
                SurfaceView surfaceView = (SurfaceView) ViewBindings.findChildViewById(view, i);
                if (surfaceView != null) {
                    i = R.id.bottomGradient;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.centerGradient;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R.id.closeButton;
                            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton != null) {
                                i = R.id.getStartedButton;
                                Button button = (Button) ViewBindings.findChildViewById(view, i);
                                if (button != null) {
                                    i = R.id.haveAccountButton;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.loader;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout != null) {
                                            return new ActivityGetStartedBinding((ConstraintLayout) view, tabLayout, loopingViewPager, surfaceView, imageView, imageView2, imageButton, button, linearLayout, frameLayout);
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
