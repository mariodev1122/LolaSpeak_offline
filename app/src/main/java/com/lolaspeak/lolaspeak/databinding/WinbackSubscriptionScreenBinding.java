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
import com.lolaspeak.lolaspeak.components.AutoScrollingImageView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.PrivacyAndTermsComponent;

/* loaded from: classes3.dex */
public final class WinbackSubscriptionScreenBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final TextView fullPriceView;
    public final Button nextButton;
    public final AutoScrollingImageView offerDiscountAnimation;
    public final TextView offerEndsView;
    public final LinearLayout priceContainer;
    public final TextView pricePerWeekView;
    private final EdgeToEdgeConstraintLayout rootView;
    public final PrivacyAndTermsComponent termsConditionsView;
    public final TextView titleView;

    private WinbackSubscriptionScreenBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, TextView textView, Button button, AutoScrollingImageView autoScrollingImageView, TextView textView2, LinearLayout linearLayout, TextView textView3, PrivacyAndTermsComponent privacyAndTermsComponent, TextView textView4) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.fullPriceView = textView;
        this.nextButton = button;
        this.offerDiscountAnimation = autoScrollingImageView;
        this.offerEndsView = textView2;
        this.priceContainer = linearLayout;
        this.pricePerWeekView = textView3;
        this.termsConditionsView = privacyAndTermsComponent;
        this.titleView = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WinbackSubscriptionScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WinbackSubscriptionScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.winback_subscription_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WinbackSubscriptionScreenBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.fullPriceView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.nextButton;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    i = R.id.offerDiscountAnimation;
                    AutoScrollingImageView autoScrollingImageView = (AutoScrollingImageView) ViewBindings.findChildViewById(view, i);
                    if (autoScrollingImageView != null) {
                        i = R.id.offerEndsView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.priceContainer;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.pricePerWeekView;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.termsConditionsView;
                                    PrivacyAndTermsComponent privacyAndTermsComponent = (PrivacyAndTermsComponent) ViewBindings.findChildViewById(view, i);
                                    if (privacyAndTermsComponent != null) {
                                        i = R.id.titleView;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            return new WinbackSubscriptionScreenBinding((EdgeToEdgeConstraintLayout) view, imageButton, textView, button, autoScrollingImageView, textView2, linearLayout, textView3, privacyAndTermsComponent, textView4);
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
