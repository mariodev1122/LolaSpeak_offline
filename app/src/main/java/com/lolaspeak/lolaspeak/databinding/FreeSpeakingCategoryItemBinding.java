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
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class FreeSpeakingCategoryItemBinding implements ViewBinding {
    public final ImageView categoryImage;
    public final TextView categoryName;
    public final GradientProgress categoryProgress;
    public final View progressBackgroundView;
    private final ConstraintLayout rootView;

    private FreeSpeakingCategoryItemBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, GradientProgress gradientProgress, View view) {
        this.rootView = constraintLayout;
        this.categoryImage = imageView;
        this.categoryName = textView;
        this.categoryProgress = gradientProgress;
        this.progressBackgroundView = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FreeSpeakingCategoryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FreeSpeakingCategoryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.free_speaking_category_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FreeSpeakingCategoryItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.categoryImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.categoryName;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.categoryProgress;
                GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                if (gradientProgress != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.progressBackgroundView))) != null) {
                    return new FreeSpeakingCategoryItemBinding((ConstraintLayout) view, imageView, textView, gradientProgress, findChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
