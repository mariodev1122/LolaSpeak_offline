package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class PaywallOfferScreenBinding implements ViewBinding {
    public final TextView allPlansTextView;
    public final ImageView backgroundVideoOverlay;
    public final SurfaceView backgroundVideoSurfaceView;
    public final TextView bulletPointTextView;
    public final TextView cancelAnytimeText;
    public final ImageButton closeButton;
    public final TextView conditionsTextView;
    public final Button continueButton;
    public final PaywallTrialGuideUiBinding fullPriceOfferScreen;
    public final LinearLayout paywallFooter;
    private final ConstraintLayout rootView;
    public final PaywallSpecialScreenBinding specialOfferScreen;
    public final ImageView specialOfferScreenBg;
    public final TextView termsTextView;

    private PaywallOfferScreenBinding(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, SurfaceView surfaceView, TextView textView2, TextView textView3, ImageButton imageButton, TextView textView4, Button button, PaywallTrialGuideUiBinding paywallTrialGuideUiBinding, LinearLayout linearLayout, PaywallSpecialScreenBinding paywallSpecialScreenBinding, ImageView imageView2, TextView textView5) {
        this.rootView = constraintLayout;
        this.allPlansTextView = textView;
        this.backgroundVideoOverlay = imageView;
        this.backgroundVideoSurfaceView = surfaceView;
        this.bulletPointTextView = textView2;
        this.cancelAnytimeText = textView3;
        this.closeButton = imageButton;
        this.conditionsTextView = textView4;
        this.continueButton = button;
        this.fullPriceOfferScreen = paywallTrialGuideUiBinding;
        this.paywallFooter = linearLayout;
        this.specialOfferScreen = paywallSpecialScreenBinding;
        this.specialOfferScreenBg = imageView2;
        this.termsTextView = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PaywallOfferScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaywallOfferScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.paywall_offer_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PaywallOfferScreenBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.allPlansTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.backgroundVideoOverlay;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.backgroundVideoSurfaceView;
                SurfaceView surfaceView = (SurfaceView) ViewBindings.findChildViewById(view, i);
                if (surfaceView != null) {
                    i = R.id.bulletPointTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.cancelAnytimeText;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.closeButton;
                            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton != null) {
                                i = R.id.conditionsTextView;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    i = R.id.continueButton;
                                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                                    if (button != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.fullPriceOfferScreen))) != null) {
                                        PaywallTrialGuideUiBinding bind = PaywallTrialGuideUiBinding.bind(findChildViewById);
                                        i = R.id.paywallFooter;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.specialOfferScreen))) != null) {
                                            PaywallSpecialScreenBinding bind2 = PaywallSpecialScreenBinding.bind(findChildViewById2);
                                            i = R.id.specialOfferScreenBg;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                i = R.id.termsTextView;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    return new PaywallOfferScreenBinding((ConstraintLayout) view, textView, imageView, surfaceView, textView2, textView3, imageButton, textView4, button, bind, linearLayout, bind2, imageView2, textView5);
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
