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
public final class PaywallTrialOptionsComponentItemBinding implements ViewBinding {
    public final TextView durationLabel;
    public final ImageView offerTickDeselected;
    public final ImageView offerTickSelected;
    public final TextView pricePerMonthLabel;
    private final View rootView;

    private PaywallTrialOptionsComponentItemBinding(View view, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2) {
        this.rootView = view;
        this.durationLabel = textView;
        this.offerTickDeselected = imageView;
        this.offerTickSelected = imageView2;
        this.pricePerMonthLabel = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static PaywallTrialOptionsComponentItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.paywall_trial_options_component_item, viewGroup);
        return bind(viewGroup);
    }

    public static PaywallTrialOptionsComponentItemBinding bind(View view) {
        int i = R.id.durationLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.offerTickDeselected;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.offerTickSelected;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.pricePerMonthLabel;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new PaywallTrialOptionsComponentItemBinding(view, textView, imageView, imageView2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
