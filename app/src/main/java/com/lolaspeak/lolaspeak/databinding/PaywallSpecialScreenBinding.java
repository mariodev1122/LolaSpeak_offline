package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AutoScrollingImageView;

/* loaded from: classes3.dex */
public final class PaywallSpecialScreenBinding implements ViewBinding {
    public final AutoScrollingImageView offerDiscountAnimation;
    public final TextView offerEndsView;
    private final ConstraintLayout rootView;
    public final TextView specialOfferBasePrice;
    public final TextView specialOfferPrice;
    public final TextView specialOfferTitle;
    public final LinearLayout specialPricesContainer;

    private PaywallSpecialScreenBinding(ConstraintLayout constraintLayout, AutoScrollingImageView autoScrollingImageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.offerDiscountAnimation = autoScrollingImageView;
        this.offerEndsView = textView;
        this.specialOfferBasePrice = textView2;
        this.specialOfferPrice = textView3;
        this.specialOfferTitle = textView4;
        this.specialPricesContainer = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PaywallSpecialScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaywallSpecialScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.paywall_special_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PaywallSpecialScreenBinding bind(View view) {
        int i = R.id.offerDiscountAnimation;
        AutoScrollingImageView autoScrollingImageView = (AutoScrollingImageView) ViewBindings.findChildViewById(view, i);
        if (autoScrollingImageView != null) {
            i = R.id.offerEndsView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.specialOfferBasePrice;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.specialOfferPrice;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.specialOfferTitle;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.specialPricesContainer;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                return new PaywallSpecialScreenBinding((ConstraintLayout) view, autoScrollingImageView, textView, textView2, textView3, textView4, linearLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
