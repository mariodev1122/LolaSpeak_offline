package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class ResentActivityItemViewBinding implements ViewBinding {
    public final ImageView chevron;
    public final BitmapShaderTextView contentTypeView;
    public final TextView headerTextView;
    public final ImageView itemImageView;
    public final View itemLock;
    public final CardView logoContainer;
    public final TextView nameTextView;
    private final ConstraintLayout rootView;
    public final View spacer;

    private ResentActivityItemViewBinding(ConstraintLayout constraintLayout, ImageView imageView, BitmapShaderTextView bitmapShaderTextView, TextView textView, ImageView imageView2, View view, CardView cardView, TextView textView2, View view2) {
        this.rootView = constraintLayout;
        this.chevron = imageView;
        this.contentTypeView = bitmapShaderTextView;
        this.headerTextView = textView;
        this.itemImageView = imageView2;
        this.itemLock = view;
        this.logoContainer = cardView;
        this.nameTextView = textView2;
        this.spacer = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ResentActivityItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResentActivityItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.resent_activity_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ResentActivityItemViewBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.chevron;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.contentTypeView;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                i = R.id.headerTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.itemImageView;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.itemLock))) != null) {
                        i = R.id.logoContainer;
                        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                        if (cardView != null) {
                            i = R.id.nameTextView;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.spacer))) != null) {
                                return new ResentActivityItemViewBinding((ConstraintLayout) view, imageView, bitmapShaderTextView, textView, imageView2, findChildViewById, cardView, textView2, findChildViewById2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
