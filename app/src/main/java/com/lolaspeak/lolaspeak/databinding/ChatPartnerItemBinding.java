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
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;

/* loaded from: classes3.dex */
public final class ChatPartnerItemBinding implements ViewBinding {
    public final View bottomLine;
    public final ImageView logoView;
    public final TextView partnerDescriptionView;
    public final ImageView partnerLogoGradient;
    public final TextView partnerNameView;
    public final DashedCircularProgressView progressView;
    private final ConstraintLayout rootView;

    private ChatPartnerItemBinding(ConstraintLayout constraintLayout, View view, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2, DashedCircularProgressView dashedCircularProgressView) {
        this.rootView = constraintLayout;
        this.bottomLine = view;
        this.logoView = imageView;
        this.partnerDescriptionView = textView;
        this.partnerLogoGradient = imageView2;
        this.partnerNameView = textView2;
        this.progressView = dashedCircularProgressView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ChatPartnerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatPartnerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_partner_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatPartnerItemBinding bind(View view) {
        int i = R.id.bottomLine;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.logoView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.partnerDescriptionView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.partnerLogoGradient;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.partnerNameView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.progressView;
                            DashedCircularProgressView dashedCircularProgressView = (DashedCircularProgressView) ViewBindings.findChildViewById(view, i);
                            if (dashedCircularProgressView != null) {
                                return new ChatPartnerItemBinding((ConstraintLayout) view, findChildViewById, imageView, textView, imageView2, textView2, dashedCircularProgressView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
