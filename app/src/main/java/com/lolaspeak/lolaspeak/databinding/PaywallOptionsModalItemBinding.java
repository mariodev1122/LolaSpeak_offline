package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class PaywallOptionsModalItemBinding implements ViewBinding {
    public final TextView basePriceLabel;
    public final TextView durationLabel;
    public final ImageView offerTickDeselected;
    public final ImageView offerTickSelected;
    public final TextView priceLabel;
    public final TextView pricePerMonthLabel;
    private final View rootView;

    private PaywallOptionsModalItemBinding(View view, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, TextView textView3, TextView textView4) {
        this.rootView = view;
        this.basePriceLabel = textView;
        this.durationLabel = textView2;
        this.offerTickDeselected = imageView;
        this.offerTickSelected = imageView2;
        this.priceLabel = textView3;
        this.pricePerMonthLabel = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static PaywallOptionsModalItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.paywall_options_modal_item, viewGroup);
        return bind(viewGroup);
    }

    public static PaywallOptionsModalItemBinding bind(View view) {
        int i = R.id.basePriceLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.durationLabel;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.offerTickDeselected;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.offerTickSelected;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.priceLabel;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.pricePerMonthLabel;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                return new PaywallOptionsModalItemBinding(view, textView, textView2, imageView, imageView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
