package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AutoScrollingImageView;
import com.lolaspeak.lolaspeak.modules.paywall.components.PaywallTrialOptionsComponent;

/* loaded from: classes3.dex */
public final class PaywallTrialGuideUiBinding implements ViewBinding {
    public final TextView cheaperThanTutorText;
    public final TextView guideOptionSubtitle1;
    public final TextView guideOptionSubtitle2;
    public final TextView guideOptionSubtitle3;
    public final TextView guideOptionTitle1;
    public final TextView guideOptionTitle2;
    public final TextView guideOptionTitle3;
    public final SwitchCompat notificationSwitch;
    public final TextView paywallTrialGuideTitle;
    public final PaywallTrialOptionsComponent paywallTrialOptions;
    public final TextView priceTextView;
    private final ConstraintLayout rootView;
    public final ConstraintLayout trialGuideContainer;
    public final AutoScrollingImageView trialPromoAnimation;
    public final ConstraintLayout trialPromoAnimationContainer;

    private PaywallTrialGuideUiBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, SwitchCompat switchCompat, TextView textView8, PaywallTrialOptionsComponent paywallTrialOptionsComponent, TextView textView9, ConstraintLayout constraintLayout2, AutoScrollingImageView autoScrollingImageView, ConstraintLayout constraintLayout3) {
        this.rootView = constraintLayout;
        this.cheaperThanTutorText = textView;
        this.guideOptionSubtitle1 = textView2;
        this.guideOptionSubtitle2 = textView3;
        this.guideOptionSubtitle3 = textView4;
        this.guideOptionTitle1 = textView5;
        this.guideOptionTitle2 = textView6;
        this.guideOptionTitle3 = textView7;
        this.notificationSwitch = switchCompat;
        this.paywallTrialGuideTitle = textView8;
        this.paywallTrialOptions = paywallTrialOptionsComponent;
        this.priceTextView = textView9;
        this.trialGuideContainer = constraintLayout2;
        this.trialPromoAnimation = autoScrollingImageView;
        this.trialPromoAnimationContainer = constraintLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PaywallTrialGuideUiBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaywallTrialGuideUiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.paywall_trial_guide_ui, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PaywallTrialGuideUiBinding bind(View view) {
        int i = R.id.cheaperThanTutorText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.guideOptionSubtitle1;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.guideOptionSubtitle2;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.guideOptionSubtitle3;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView4 != null) {
                        i = R.id.guideOptionTitle1;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView5 != null) {
                            i = R.id.guideOptionTitle2;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView6 != null) {
                                i = R.id.guideOptionTitle3;
                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView7 != null) {
                                    i = R.id.notificationSwitch;
                                    SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(view, i);
                                    if (switchCompat != null) {
                                        i = R.id.paywallTrialGuideTitle;
                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView8 != null) {
                                            i = R.id.paywallTrialOptions;
                                            PaywallTrialOptionsComponent paywallTrialOptionsComponent = (PaywallTrialOptionsComponent) ViewBindings.findChildViewById(view, i);
                                            if (paywallTrialOptionsComponent != null) {
                                                i = R.id.priceTextView;
                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView9 != null) {
                                                    i = R.id.trialGuideContainer;
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                    if (constraintLayout != null) {
                                                        i = R.id.trialPromoAnimation;
                                                        AutoScrollingImageView autoScrollingImageView = (AutoScrollingImageView) ViewBindings.findChildViewById(view, i);
                                                        if (autoScrollingImageView != null) {
                                                            i = R.id.trialPromoAnimationContainer;
                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                            if (constraintLayout2 != null) {
                                                                return new PaywallTrialGuideUiBinding((ConstraintLayout) view, textView, textView2, textView3, textView4, textView5, textView6, textView7, switchCompat, textView8, paywallTrialOptionsComponent, textView9, constraintLayout, autoScrollingImageView, constraintLayout2);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
