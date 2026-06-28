package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class PaywallTrialGuideScreenBinding implements ViewBinding {
    public final TextView allPlansTextView;
    public final TextView cancelAnytimeText;
    public final ImageButton closeButtonTrialGuide;
    public final TextView conditionsTextView;
    public final Button continueButton;
    public final PaywallTrialGuideUiBinding fullPriceOfferScreen;
    public final LinearLayout paywallFooter;
    private final EdgeToEdgeConstraintLayout rootView;
    public final TextView termsTextView;

    private PaywallTrialGuideScreenBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, TextView textView, TextView textView2, ImageButton imageButton, TextView textView3, Button button, PaywallTrialGuideUiBinding paywallTrialGuideUiBinding, LinearLayout linearLayout, TextView textView4) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.allPlansTextView = textView;
        this.cancelAnytimeText = textView2;
        this.closeButtonTrialGuide = imageButton;
        this.conditionsTextView = textView3;
        this.continueButton = button;
        this.fullPriceOfferScreen = paywallTrialGuideUiBinding;
        this.paywallFooter = linearLayout;
        this.termsTextView = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PaywallTrialGuideScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaywallTrialGuideScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.paywall_trial_guide_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PaywallTrialGuideScreenBinding bind(View view) {
        View findChildViewById;
        int i = R.id.allPlansTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.cancelAnytimeText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.closeButtonTrialGuide;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null) {
                    i = R.id.conditionsTextView;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.continueButton;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.fullPriceOfferScreen))) != null) {
                            PaywallTrialGuideUiBinding bind = PaywallTrialGuideUiBinding.bind(findChildViewById);
                            i = R.id.paywallFooter;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.termsTextView;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    return new PaywallTrialGuideScreenBinding((EdgeToEdgeConstraintLayout) view, textView, textView2, imageButton, textView3, button, bind, linearLayout, textView4);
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
