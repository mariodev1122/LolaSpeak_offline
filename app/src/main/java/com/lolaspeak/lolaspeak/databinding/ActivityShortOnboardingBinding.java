package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;

/* loaded from: classes3.dex */
public final class ActivityShortOnboardingBinding implements ViewBinding {
    public final ViewPager2 contentPager;
    public final Button nextButton;
    public final SegmentedProgressBar progressBar;
    private final ConstraintLayout rootView;

    private ActivityShortOnboardingBinding(ConstraintLayout constraintLayout, ViewPager2 viewPager2, Button button, SegmentedProgressBar segmentedProgressBar) {
        this.rootView = constraintLayout;
        this.contentPager = viewPager2;
        this.nextButton = button;
        this.progressBar = segmentedProgressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityShortOnboardingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityShortOnboardingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_short_onboarding, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityShortOnboardingBinding bind(View view) {
        int i = R.id.contentPager;
        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
        if (viewPager2 != null) {
            i = R.id.nextButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.progressBar;
                SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                if (segmentedProgressBar != null) {
                    return new ActivityShortOnboardingBinding((ConstraintLayout) view, viewPager2, button, segmentedProgressBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
