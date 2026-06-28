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
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class AwardProgressItemBinding implements ViewBinding {
    public final TextView awardKind;
    public final BitmapShaderTextView awardLevel;
    public final ImageView awardLogo;
    public final GradientProgress awardProgress;
    public final TextView awardStats;
    private final ConstraintLayout rootView;

    private AwardProgressItemBinding(ConstraintLayout constraintLayout, TextView textView, BitmapShaderTextView bitmapShaderTextView, ImageView imageView, GradientProgress gradientProgress, TextView textView2) {
        this.rootView = constraintLayout;
        this.awardKind = textView;
        this.awardLevel = bitmapShaderTextView;
        this.awardLogo = imageView;
        this.awardProgress = gradientProgress;
        this.awardStats = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static AwardProgressItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AwardProgressItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.award_progress_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static AwardProgressItemBinding bind(View view) {
        int i = R.id.awardKind;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.awardLevel;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                i = R.id.awardLogo;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.awardProgress;
                    GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                    if (gradientProgress != null) {
                        i = R.id.awardStats;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new AwardProgressItemBinding((ConstraintLayout) view, textView, bitmapShaderTextView, imageView, gradientProgress, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
