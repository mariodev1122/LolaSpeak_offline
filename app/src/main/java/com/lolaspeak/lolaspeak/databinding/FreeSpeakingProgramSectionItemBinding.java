package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientBorderView;

/* loaded from: classes3.dex */
public final class FreeSpeakingProgramSectionItemBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final GradientBorderView sectionBorderView;
    public final FrameLayout sectionCompletedView;
    public final ImageView sectionGlowView;
    public final TextView sectionNameView;
    public final RecyclerView topicItemsRecyclerView;

    private FreeSpeakingProgramSectionItemBinding(ConstraintLayout constraintLayout, GradientBorderView gradientBorderView, FrameLayout frameLayout, ImageView imageView, TextView textView, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.sectionBorderView = gradientBorderView;
        this.sectionCompletedView = frameLayout;
        this.sectionGlowView = imageView;
        this.sectionNameView = textView;
        this.topicItemsRecyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FreeSpeakingProgramSectionItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FreeSpeakingProgramSectionItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.free_speaking_program_section_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FreeSpeakingProgramSectionItemBinding bind(View view) {
        int i = R.id.sectionBorderView;
        GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
        if (gradientBorderView != null) {
            i = R.id.sectionCompletedView;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.sectionGlowView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.sectionNameView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.topicItemsRecyclerView;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            return new FreeSpeakingProgramSectionItemBinding((ConstraintLayout) view, gradientBorderView, frameLayout, imageView, textView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
