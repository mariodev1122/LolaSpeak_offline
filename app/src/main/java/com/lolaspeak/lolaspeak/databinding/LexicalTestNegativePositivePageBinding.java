package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientBorderView;

/* loaded from: classes3.dex */
public final class LexicalTestNegativePositivePageBinding implements ViewBinding {
    public final ShapeableImageView negativeBackgroundImage;
    public final GradientBorderView negativeBorderView;
    public final ConstraintLayout negativeButton;
    public final ImageView negativeThumbImage;
    public final ShapeableImageView positiveBackgroundImage;
    public final GradientBorderView positiveBorderView;
    public final ConstraintLayout positiveButton;
    public final ImageView positiveThumbImage;
    private final ConstraintLayout rootView;
    public final TextView singleText;
    public final TextView taskText;

    private LexicalTestNegativePositivePageBinding(ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, GradientBorderView gradientBorderView, ConstraintLayout constraintLayout2, ImageView imageView, ShapeableImageView shapeableImageView2, GradientBorderView gradientBorderView2, ConstraintLayout constraintLayout3, ImageView imageView2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.negativeBackgroundImage = shapeableImageView;
        this.negativeBorderView = gradientBorderView;
        this.negativeButton = constraintLayout2;
        this.negativeThumbImage = imageView;
        this.positiveBackgroundImage = shapeableImageView2;
        this.positiveBorderView = gradientBorderView2;
        this.positiveButton = constraintLayout3;
        this.positiveThumbImage = imageView2;
        this.singleText = textView;
        this.taskText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LexicalTestNegativePositivePageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LexicalTestNegativePositivePageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.lexical_test_negative_positive_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static LexicalTestNegativePositivePageBinding bind(View view) {
        int i = R.id.negativeBackgroundImage;
        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
        if (shapeableImageView != null) {
            i = R.id.negativeBorderView;
            GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
            if (gradientBorderView != null) {
                i = R.id.negativeButton;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.negativeThumbImage;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.positiveBackgroundImage;
                        ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                        if (shapeableImageView2 != null) {
                            i = R.id.positiveBorderView;
                            GradientBorderView gradientBorderView2 = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                            if (gradientBorderView2 != null) {
                                i = R.id.positiveButton;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout2 != null) {
                                    i = R.id.positiveThumbImage;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.singleText;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.taskText;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                return new LexicalTestNegativePositivePageBinding((ConstraintLayout) view, shapeableImageView, gradientBorderView, constraintLayout, imageView, shapeableImageView2, gradientBorderView2, constraintLayout2, imageView2, textView, textView2);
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
