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
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientBorderView;

/* loaded from: classes3.dex */
public final class GrammarExerciseItemBinding implements ViewBinding {
    public final GradientBorderView borderView;
    public final View completedIcon;
    public final ConstraintLayout contentContainer;
    public final View evenBottomLink;
    public final View firstCurrentLink;
    public final ImageView imageCover;
    public final ShapeableImageView itemGlowView;
    public final TextView itemTitleText;
    public final View oddBottomLink;
    private final FrameLayout rootView;
    public final TextView startText;

    private GrammarExerciseItemBinding(FrameLayout frameLayout, GradientBorderView gradientBorderView, View view, ConstraintLayout constraintLayout, View view2, View view3, ImageView imageView, ShapeableImageView shapeableImageView, TextView textView, View view4, TextView textView2) {
        this.rootView = frameLayout;
        this.borderView = gradientBorderView;
        this.completedIcon = view;
        this.contentContainer = constraintLayout;
        this.evenBottomLink = view2;
        this.firstCurrentLink = view3;
        this.imageCover = imageView;
        this.itemGlowView = shapeableImageView;
        this.itemTitleText = textView;
        this.oddBottomLink = view4;
        this.startText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static GrammarExerciseItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GrammarExerciseItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.grammar_exercise_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GrammarExerciseItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.borderView;
        GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
        if (gradientBorderView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.completedIcon))) != null) {
            i = R.id.contentContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.evenBottomLink))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.firstCurrentLink))) != null) {
                i = R.id.imageCover;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.itemGlowView;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                    if (shapeableImageView != null) {
                        i = R.id.itemTitleText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.oddBottomLink))) != null) {
                            i = R.id.startText;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new GrammarExerciseItemBinding((FrameLayout) view, gradientBorderView, findChildViewById, constraintLayout, findChildViewById2, findChildViewById3, imageView, shapeableImageView, textView, findChildViewById4, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
