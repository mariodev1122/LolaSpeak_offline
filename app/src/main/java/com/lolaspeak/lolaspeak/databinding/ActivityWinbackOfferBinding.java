package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.PaywallSuccessComponent;
import com.lolaspeak.lolaspeak.components.StaticViewPager;

/* loaded from: classes3.dex */
public final class ActivityWinbackOfferBinding implements ViewBinding {
    public final LinearLayout loader;
    private final ConstraintLayout rootView;
    public final PaywallSuccessComponent successScreen;
    public final StaticViewPager viewPager;
    public final WinbackFeedbackScreenBinding winBackFeedbackScreen;
    public final WinbackStartScreenBinding winBackStartScreen;
    public final WinbackSubscriptionScreenBinding winBackSubscriptionScreen;

    private ActivityWinbackOfferBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, PaywallSuccessComponent paywallSuccessComponent, StaticViewPager staticViewPager, WinbackFeedbackScreenBinding winbackFeedbackScreenBinding, WinbackStartScreenBinding winbackStartScreenBinding, WinbackSubscriptionScreenBinding winbackSubscriptionScreenBinding) {
        this.rootView = constraintLayout;
        this.loader = linearLayout;
        this.successScreen = paywallSuccessComponent;
        this.viewPager = staticViewPager;
        this.winBackFeedbackScreen = winbackFeedbackScreenBinding;
        this.winBackStartScreen = winbackStartScreenBinding;
        this.winBackSubscriptionScreen = winbackSubscriptionScreenBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityWinbackOfferBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWinbackOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_winback_offer, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityWinbackOfferBinding bind(View view) {
        View findChildViewById;
        int i = R.id.loader;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.successScreen;
            PaywallSuccessComponent paywallSuccessComponent = (PaywallSuccessComponent) ViewBindings.findChildViewById(view, i);
            if (paywallSuccessComponent != null) {
                i = R.id.viewPager;
                StaticViewPager staticViewPager = (StaticViewPager) ViewBindings.findChildViewById(view, i);
                if (staticViewPager != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.winBackFeedbackScreen))) != null) {
                    WinbackFeedbackScreenBinding bind = WinbackFeedbackScreenBinding.bind(findChildViewById);
                    i = R.id.winBackStartScreen;
                    View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById2 != null) {
                        WinbackStartScreenBinding bind2 = WinbackStartScreenBinding.bind(findChildViewById2);
                        i = R.id.winBackSubscriptionScreen;
                        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById3 != null) {
                            return new ActivityWinbackOfferBinding((ConstraintLayout) view, linearLayout, paywallSuccessComponent, staticViewPager, bind, bind2, WinbackSubscriptionScreenBinding.bind(findChildViewById3));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
