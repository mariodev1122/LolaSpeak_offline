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

/* loaded from: classes3.dex */
public final class SectionCompletedComponentBinding implements ViewBinding {
    public final TextView lessonsCountView;
    private final View rootView;
    public final TextView sectionCompletedText;
    public final FrameLayout sectionCompletedView;
    public final ConstraintLayout sectionDataContainer;
    public final ShapeableImageView sectionGlowView;
    public final ImageView sectionImageView;
    public final TextView sectionNameView;

    private SectionCompletedComponentBinding(View view, TextView textView, TextView textView2, FrameLayout frameLayout, ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, ImageView imageView, TextView textView3) {
        this.rootView = view;
        this.lessonsCountView = textView;
        this.sectionCompletedText = textView2;
        this.sectionCompletedView = frameLayout;
        this.sectionDataContainer = constraintLayout;
        this.sectionGlowView = shapeableImageView;
        this.sectionImageView = imageView;
        this.sectionNameView = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static SectionCompletedComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.section_completed_component, viewGroup);
        return bind(viewGroup);
    }

    public static SectionCompletedComponentBinding bind(View view) {
        int i = R.id.lessonsCountView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.sectionCompletedText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.sectionCompletedView;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.sectionDataContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.sectionGlowView;
                        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                        if (shapeableImageView != null) {
                            i = R.id.sectionImageView;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.sectionNameView;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    return new SectionCompletedComponentBinding(view, textView, textView2, frameLayout, constraintLayout, shapeableImageView, imageView, textView3);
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
