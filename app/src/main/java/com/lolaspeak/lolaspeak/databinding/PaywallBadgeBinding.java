package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class PaywallBadgeBinding implements ViewBinding {
    public final View arrowView;
    public final TextView badgeTextCenter;
    public final TextView badgeTextLeft;
    public final ImageView giftForYouImage;
    public final TextView giftForYouText;
    public final View iconView;
    private final ConstraintLayout rootView;
    public final FrameLayout timerContainer;
    public final TextView timerTextView;

    private PaywallBadgeBinding(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2, ImageView imageView, TextView textView3, View view2, FrameLayout frameLayout, TextView textView4) {
        this.rootView = constraintLayout;
        this.arrowView = view;
        this.badgeTextCenter = textView;
        this.badgeTextLeft = textView2;
        this.giftForYouImage = imageView;
        this.giftForYouText = textView3;
        this.iconView = view2;
        this.timerContainer = frameLayout;
        this.timerTextView = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PaywallBadgeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaywallBadgeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.paywall_badge, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PaywallBadgeBinding bind(View view) {
        View findChildViewById;
        int i = R.id.arrowView;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            i = R.id.badgeTextCenter;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.badgeTextLeft;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.giftForYouImage;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.giftForYouText;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.iconView))) != null) {
                            i = R.id.timerContainer;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.timerTextView;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    return new PaywallBadgeBinding((ConstraintLayout) view, findChildViewById2, textView, textView2, imageView, textView3, findChildViewById, frameLayout, textView4);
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
