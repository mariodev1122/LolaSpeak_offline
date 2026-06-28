package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.CustomTabLayout;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.PaywallSuccessComponent;

/* loaded from: classes3.dex */
public final class ActivityMainBinding implements ViewBinding {
    public final ImageView bottomGradient;
    public final CustomTabLayout bottomNavigation;
    public final EdgeToEdgeConstraintLayout bottomNavigationContainer;
    public final ViewPager2 container;
    public final ConstraintLayout loader;
    public final TextView loaderMessage;
    public final CircularProgressIndicator loaderProgress;
    public final BitmapShaderTextView loaderTitle;
    public final Guideline middleGuideLine;
    private final ConstraintLayout rootView;
    public final PaywallSuccessComponent successScreen;

    private ActivityMainBinding(ConstraintLayout constraintLayout, ImageView imageView, CustomTabLayout customTabLayout, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ViewPager2 viewPager2, ConstraintLayout constraintLayout2, TextView textView, CircularProgressIndicator circularProgressIndicator, BitmapShaderTextView bitmapShaderTextView, Guideline guideline, PaywallSuccessComponent paywallSuccessComponent) {
        this.rootView = constraintLayout;
        this.bottomGradient = imageView;
        this.bottomNavigation = customTabLayout;
        this.bottomNavigationContainer = edgeToEdgeConstraintLayout;
        this.container = viewPager2;
        this.loader = constraintLayout2;
        this.loaderMessage = textView;
        this.loaderProgress = circularProgressIndicator;
        this.loaderTitle = bitmapShaderTextView;
        this.middleGuideLine = guideline;
        this.successScreen = paywallSuccessComponent;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityMainBinding bind(View view) {
        int i = R.id.bottomGradient;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.bottomNavigation;
            CustomTabLayout customTabLayout = (CustomTabLayout) ViewBindings.findChildViewById(view, i);
            if (customTabLayout != null) {
                i = R.id.bottomNavigationContainer;
                EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (edgeToEdgeConstraintLayout != null) {
                    i = R.id.container;
                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                    if (viewPager2 != null) {
                        i = R.id.loader;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout != null) {
                            i = R.id.loaderMessage;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.loaderProgress;
                                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
                                if (circularProgressIndicator != null) {
                                    i = R.id.loaderTitle;
                                    BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                                    if (bitmapShaderTextView != null) {
                                        i = R.id.middleGuideLine;
                                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                        if (guideline != null) {
                                            i = R.id.successScreen;
                                            PaywallSuccessComponent paywallSuccessComponent = (PaywallSuccessComponent) ViewBindings.findChildViewById(view, i);
                                            if (paywallSuccessComponent != null) {
                                                return new ActivityMainBinding((ConstraintLayout) view, imageView, customTabLayout, edgeToEdgeConstraintLayout, viewPager2, constraintLayout, textView, circularProgressIndicator, bitmapShaderTextView, guideline, paywallSuccessComponent);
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
