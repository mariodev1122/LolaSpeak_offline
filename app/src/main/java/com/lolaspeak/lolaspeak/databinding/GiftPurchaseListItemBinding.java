package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class GiftPurchaseListItemBinding implements ViewBinding {
    public final TextView activatedText;
    public final TextView activationCodeLabel;
    public final TextView activationCodeText;
    public final ImageView bottomLineView;
    public final TextView giftedSubscriptionText;
    public final BitmapShaderTextView periodText;
    private final ConstraintLayout rootView;
    public final ConstraintLayout shareButton;
    public final BitmapShaderTextView shareText;
    public final ImageView topLineView;

    private GiftPurchaseListItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4, BitmapShaderTextView bitmapShaderTextView, ConstraintLayout constraintLayout2, BitmapShaderTextView bitmapShaderTextView2, ImageView imageView2) {
        this.rootView = constraintLayout;
        this.activatedText = textView;
        this.activationCodeLabel = textView2;
        this.activationCodeText = textView3;
        this.bottomLineView = imageView;
        this.giftedSubscriptionText = textView4;
        this.periodText = bitmapShaderTextView;
        this.shareButton = constraintLayout2;
        this.shareText = bitmapShaderTextView2;
        this.topLineView = imageView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static GiftPurchaseListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GiftPurchaseListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.gift_purchase_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GiftPurchaseListItemBinding bind(View view) {
        int i = R.id.activatedText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.activationCodeLabel;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.activationCodeText;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.bottomLineView;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.giftedSubscriptionText;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.periodText;
                            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                            if (bitmapShaderTextView != null) {
                                i = R.id.shareButton;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout != null) {
                                    i = R.id.shareText;
                                    BitmapShaderTextView bitmapShaderTextView2 = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                                    if (bitmapShaderTextView2 != null) {
                                        i = R.id.topLineView;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            return new GiftPurchaseListItemBinding((ConstraintLayout) view, textView, textView2, textView3, imageView, textView4, bitmapShaderTextView, constraintLayout, bitmapShaderTextView2, imageView2);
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
