package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class JourneySectionsListItemBinding implements ViewBinding {
    public final TextView lessonsCountView;
    private final LinearLayout rootView;
    public final FrameLayout sectionCompletedView;
    public final ConstraintLayout sectionDataContainer;
    public final TextView sectionDescriptionView;
    public final ImageView sectionGlowView;
    public final ImageView sectionImageView;
    public final ImageView sectionListLineView;
    public final TextView sectionNameView;
    public final GradientProgress sectionProgressView;

    private JourneySectionsListItemBinding(LinearLayout linearLayout, TextView textView, FrameLayout frameLayout, ConstraintLayout constraintLayout, TextView textView2, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView3, GradientProgress gradientProgress) {
        this.rootView = linearLayout;
        this.lessonsCountView = textView;
        this.sectionCompletedView = frameLayout;
        this.sectionDataContainer = constraintLayout;
        this.sectionDescriptionView = textView2;
        this.sectionGlowView = imageView;
        this.sectionImageView = imageView2;
        this.sectionListLineView = imageView3;
        this.sectionNameView = textView3;
        this.sectionProgressView = gradientProgress;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static JourneySectionsListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static JourneySectionsListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.journey_sections_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static JourneySectionsListItemBinding bind(View view) {
        int i = R.id.lessonsCountView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.sectionCompletedView;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.sectionDataContainer;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.sectionDescriptionView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.sectionGlowView;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.sectionImageView;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.sectionListLineView;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null) {
                                    i = R.id.sectionNameView;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.sectionProgressView;
                                        GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                                        if (gradientProgress != null) {
                                            return new JourneySectionsListItemBinding((LinearLayout) view, textView, frameLayout, constraintLayout, textView2, imageView, imageView2, imageView3, textView3, gradientProgress);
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
