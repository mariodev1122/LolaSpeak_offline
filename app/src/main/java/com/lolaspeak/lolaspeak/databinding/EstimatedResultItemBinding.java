package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class EstimatedResultItemBinding implements ViewBinding {
    public final ImageView coverImage;
    public final Guideline guideLine;
    public final TextView learnToText;
    public final BitmapShaderTextView periodText;
    public final TextView resultDescriptionLastText;
    public final TextView resultDescriptionText;
    public final TextView resultValueText;
    private final ConstraintLayout rootView;

    private EstimatedResultItemBinding(ConstraintLayout constraintLayout, ImageView imageView, Guideline guideline, TextView textView, BitmapShaderTextView bitmapShaderTextView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.coverImage = imageView;
        this.guideLine = guideline;
        this.learnToText = textView;
        this.periodText = bitmapShaderTextView;
        this.resultDescriptionLastText = textView2;
        this.resultDescriptionText = textView3;
        this.resultValueText = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EstimatedResultItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EstimatedResultItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.estimated_result_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EstimatedResultItemBinding bind(View view) {
        int i = R.id.coverImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.guideLine;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.learnToText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.periodText;
                    BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                    if (bitmapShaderTextView != null) {
                        i = R.id.resultDescriptionLastText;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.resultDescriptionText;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.resultValueText;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    return new EstimatedResultItemBinding((ConstraintLayout) view, imageView, guideline, textView, bitmapShaderTextView, textView2, textView3, textView4);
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
