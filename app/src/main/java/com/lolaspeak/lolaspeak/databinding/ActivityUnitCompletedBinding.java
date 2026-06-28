package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.RtlViewPager;

/* loaded from: classes3.dex */
public final class ActivityUnitCompletedBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final Button continueButton;
    public final LinearLayout loader;
    private final ConstraintLayout rootView;
    public final TabLayout tabLayout;
    public final RtlViewPager viewPager;

    private ActivityUnitCompletedBinding(ConstraintLayout constraintLayout, ImageButton imageButton, Button button, LinearLayout linearLayout, TabLayout tabLayout, RtlViewPager rtlViewPager) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.loader = linearLayout;
        this.tabLayout = tabLayout;
        this.viewPager = rtlViewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityUnitCompletedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityUnitCompletedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_unit_completed, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityUnitCompletedBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.continueButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.loader;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.tabLayout;
                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                    if (tabLayout != null) {
                        i = R.id.viewPager;
                        RtlViewPager rtlViewPager = (RtlViewPager) ViewBindings.findChildViewById(view, i);
                        if (rtlViewPager != null) {
                            return new ActivityUnitCompletedBinding((ConstraintLayout) view, imageButton, button, linearLayout, tabLayout, rtlViewPager);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
