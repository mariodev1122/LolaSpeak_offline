package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;

/* loaded from: classes3.dex */
public final class ActivityFirstLaunchBinding implements ViewBinding {
    public final ConstraintLayout buttonsContainer;
    public final Button continueButton;
    public final ViewPager2 framesContainer;
    public final FrameLayout loader;
    public final ImageButton prevButton;
    public final SegmentedProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final TextView skipTextView;

    private ActivityFirstLaunchBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, ViewPager2 viewPager2, FrameLayout frameLayout, ImageButton imageButton, SegmentedProgressBar segmentedProgressBar, TextView textView) {
        this.rootView = constraintLayout;
        this.buttonsContainer = constraintLayout2;
        this.continueButton = button;
        this.framesContainer = viewPager2;
        this.loader = frameLayout;
        this.prevButton = imageButton;
        this.progressBar = segmentedProgressBar;
        this.skipTextView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFirstLaunchBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityFirstLaunchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_first_launch, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityFirstLaunchBinding bind(View view) {
        int i = R.id.buttonsContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.continueButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.framesContainer;
                ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                if (viewPager2 != null) {
                    i = R.id.loader;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.prevButton;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton != null) {
                            i = R.id.progressBar;
                            SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                            if (segmentedProgressBar != null) {
                                i = R.id.skipTextView;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    return new ActivityFirstLaunchBinding((ConstraintLayout) view, constraintLayout, button, viewPager2, frameLayout, imageButton, segmentedProgressBar, textView);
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
