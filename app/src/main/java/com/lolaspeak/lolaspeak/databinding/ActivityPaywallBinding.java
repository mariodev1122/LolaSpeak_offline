package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.PaywallSuccessComponent;

/* loaded from: classes3.dex */
public final class ActivityPaywallBinding implements ViewBinding {
    public final ScrollView contentScrollView;
    public final PaywallOfferScreenBinding mainOfferScreen;
    public final PaywallNextLevelScreenBinding nextLevelScreen;
    public final PaywallPalmsAndStarsScreenBinding palmsAndStarsScreen;
    private final FrameLayout rootView;
    public final PaywallSuccessComponent successScreen;
    public final PaywallTrialGuideScreenBinding trialGuideScreen;
    public final PaywallVideoClipsScreenBinding videoClipsScreen;

    private ActivityPaywallBinding(FrameLayout frameLayout, ScrollView scrollView, PaywallOfferScreenBinding paywallOfferScreenBinding, PaywallNextLevelScreenBinding paywallNextLevelScreenBinding, PaywallPalmsAndStarsScreenBinding paywallPalmsAndStarsScreenBinding, PaywallSuccessComponent paywallSuccessComponent, PaywallTrialGuideScreenBinding paywallTrialGuideScreenBinding, PaywallVideoClipsScreenBinding paywallVideoClipsScreenBinding) {
        this.rootView = frameLayout;
        this.contentScrollView = scrollView;
        this.mainOfferScreen = paywallOfferScreenBinding;
        this.nextLevelScreen = paywallNextLevelScreenBinding;
        this.palmsAndStarsScreen = paywallPalmsAndStarsScreenBinding;
        this.successScreen = paywallSuccessComponent;
        this.trialGuideScreen = paywallTrialGuideScreenBinding;
        this.videoClipsScreen = paywallVideoClipsScreenBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityPaywallBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityPaywallBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_paywall, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityPaywallBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.contentScrollView;
        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
        if (scrollView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.mainOfferScreen))) != null) {
            PaywallOfferScreenBinding bind = PaywallOfferScreenBinding.bind(findChildViewById);
            i = R.id.nextLevelScreen;
            View findChildViewById3 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById3 != null) {
                PaywallNextLevelScreenBinding bind2 = PaywallNextLevelScreenBinding.bind(findChildViewById3);
                i = R.id.palmsAndStarsScreen;
                View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById4 != null) {
                    PaywallPalmsAndStarsScreenBinding bind3 = PaywallPalmsAndStarsScreenBinding.bind(findChildViewById4);
                    i = R.id.successScreen;
                    PaywallSuccessComponent paywallSuccessComponent = (PaywallSuccessComponent) ViewBindings.findChildViewById(view, i);
                    if (paywallSuccessComponent != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.trialGuideScreen))) != null) {
                        PaywallTrialGuideScreenBinding bind4 = PaywallTrialGuideScreenBinding.bind(findChildViewById2);
                        i = R.id.videoClipsScreen;
                        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById5 != null) {
                            return new ActivityPaywallBinding((FrameLayout) view, scrollView, bind, bind2, bind3, paywallSuccessComponent, bind4, PaywallVideoClipsScreenBinding.bind(findChildViewById5));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
