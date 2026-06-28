package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class PaywallNewFullPriceOfferDetailsBinding implements ViewBinding {
    public final TextView daysFreeText;
    public final TextView dueOnDateText;
    public final TextView dueTodayText;
    public final TextView priceThenText;
    public final LinearLayout priceTodayContainer;
    public final TextView priceTodayText;
    private final View rootView;

    private PaywallNewFullPriceOfferDetailsBinding(View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, LinearLayout linearLayout, TextView textView5) {
        this.rootView = view;
        this.daysFreeText = textView;
        this.dueOnDateText = textView2;
        this.dueTodayText = textView3;
        this.priceThenText = textView4;
        this.priceTodayContainer = linearLayout;
        this.priceTodayText = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static PaywallNewFullPriceOfferDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.paywall_new_full_price_offer_details, viewGroup);
        return bind(viewGroup);
    }

    public static PaywallNewFullPriceOfferDetailsBinding bind(View view) {
        int i = R.id.daysFreeText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.dueOnDateText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.dueTodayText;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.priceThenText;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView4 != null) {
                        i = R.id.priceTodayContainer;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.priceTodayText;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView5 != null) {
                                return new PaywallNewFullPriceOfferDetailsBinding(view, textView, textView2, textView3, textView4, linearLayout, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
