package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class ShortOnboardingFreeTrialEnabledPageBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final FrameLayout switchContainer;
    public final View switchDisabled;
    public final View switchEnabled;
    public final View switchIndicator;
    public final BitmapShaderTextView title;

    private ShortOnboardingFreeTrialEnabledPageBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, View view, View view2, View view3, BitmapShaderTextView bitmapShaderTextView) {
        this.rootView = constraintLayout;
        this.switchContainer = frameLayout;
        this.switchDisabled = view;
        this.switchEnabled = view2;
        this.switchIndicator = view3;
        this.title = bitmapShaderTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ShortOnboardingFreeTrialEnabledPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShortOnboardingFreeTrialEnabledPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.short_onboarding_free_trial_enabled_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ShortOnboardingFreeTrialEnabledPageBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.switchContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.switchDisabled))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.switchEnabled))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.switchIndicator))) != null) {
            i = R.id.title;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                return new ShortOnboardingFreeTrialEnabledPageBinding((ConstraintLayout) view, frameLayout, findChildViewById, findChildViewById2, findChildViewById3, bitmapShaderTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
