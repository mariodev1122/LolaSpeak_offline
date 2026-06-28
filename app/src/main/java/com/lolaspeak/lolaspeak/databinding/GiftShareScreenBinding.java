package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.flexbox.FlexboxLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class GiftShareScreenBinding implements ViewBinding {
    public final TextView activationCodeLabel;
    public final TextView activationCodeText;
    public final ConstraintLayout copyCodeButton;
    public final ImageView copyIcon;
    public final ImageView giftLogo;
    public final BitmapShaderTextView purchaseCompletedText;
    public final TextView purchasedPeriodText;
    private final EdgeToEdgeConstraintLayout rootView;
    public final FlexboxLayout savedInText;
    public final LinearLayout shareButton;
    public final ImageButton shareCloseButton;
    public final ImageView starImage;

    private GiftShareScreenBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, TextView textView, TextView textView2, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, BitmapShaderTextView bitmapShaderTextView, TextView textView3, FlexboxLayout flexboxLayout, LinearLayout linearLayout, ImageButton imageButton, ImageView imageView3) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.activationCodeLabel = textView;
        this.activationCodeText = textView2;
        this.copyCodeButton = constraintLayout;
        this.copyIcon = imageView;
        this.giftLogo = imageView2;
        this.purchaseCompletedText = bitmapShaderTextView;
        this.purchasedPeriodText = textView3;
        this.savedInText = flexboxLayout;
        this.shareButton = linearLayout;
        this.shareCloseButton = imageButton;
        this.starImage = imageView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static GiftShareScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GiftShareScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.gift_share_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GiftShareScreenBinding bind(View view) {
        int i = R.id.activationCodeLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.activationCodeText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.copyCodeButton;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.copyIcon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.giftLogo;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R.id.purchaseCompletedText;
                            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                            if (bitmapShaderTextView != null) {
                                i = R.id.purchasedPeriodText;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.savedInText;
                                    FlexboxLayout flexboxLayout = (FlexboxLayout) ViewBindings.findChildViewById(view, i);
                                    if (flexboxLayout != null) {
                                        i = R.id.shareButton;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.shareCloseButton;
                                            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton != null) {
                                                i = R.id.starImage;
                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView3 != null) {
                                                    return new GiftShareScreenBinding((EdgeToEdgeConstraintLayout) view, textView, textView2, constraintLayout, imageView, imageView2, bitmapShaderTextView, textView3, flexboxLayout, linearLayout, imageButton, imageView3);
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
