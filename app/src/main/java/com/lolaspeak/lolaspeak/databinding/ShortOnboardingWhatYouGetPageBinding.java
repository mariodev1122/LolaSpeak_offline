package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.asksira.loopingviewpager.LoopingViewPager;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class ShortOnboardingWhatYouGetPageBinding implements ViewBinding {
    public final ImageView appAchievementImage;
    public final ConstraintLayout edgeToEdgeContentContainer;
    private final ConstraintLayout rootView;
    public final BitmapShaderTextView title;
    public final TabLayout whatYouGetPageIndicator;
    public final LoopingViewPager whatYouGetPager;

    private ShortOnboardingWhatYouGetPageBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, BitmapShaderTextView bitmapShaderTextView, TabLayout tabLayout, LoopingViewPager loopingViewPager) {
        this.rootView = constraintLayout;
        this.appAchievementImage = imageView;
        this.edgeToEdgeContentContainer = constraintLayout2;
        this.title = bitmapShaderTextView;
        this.whatYouGetPageIndicator = tabLayout;
        this.whatYouGetPager = loopingViewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ShortOnboardingWhatYouGetPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShortOnboardingWhatYouGetPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.short_onboarding_what_you_get_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ShortOnboardingWhatYouGetPageBinding bind(View view) {
        int i = R.id.appAchievementImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.edgeToEdgeContentContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.title;
                BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                if (bitmapShaderTextView != null) {
                    i = R.id.whatYouGetPageIndicator;
                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                    if (tabLayout != null) {
                        i = R.id.whatYouGetPager;
                        LoopingViewPager loopingViewPager = (LoopingViewPager) ViewBindings.findChildViewById(view, i);
                        if (loopingViewPager != null) {
                            return new ShortOnboardingWhatYouGetPageBinding((ConstraintLayout) view, imageView, constraintLayout, bitmapShaderTextView, tabLayout, loopingViewPager);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
