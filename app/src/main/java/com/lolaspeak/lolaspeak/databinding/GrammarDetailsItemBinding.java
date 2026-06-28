package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class GrammarDetailsItemBinding implements ViewBinding {
    public final View chevronIcon;
    public final ConstraintLayout contentContainer;
    public final TextView contentTextView;
    public final RecyclerView correctionRecyclerView;
    public final ShapeableImageView grammarDetailsHeaderTextGradient;
    public final ConstraintLayout headerContainer;
    public final TextView headerTextView;
    private final ConstraintLayout rootView;

    private GrammarDetailsItemBinding(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, TextView textView, RecyclerView recyclerView, ShapeableImageView shapeableImageView, ConstraintLayout constraintLayout3, TextView textView2) {
        this.rootView = constraintLayout;
        this.chevronIcon = view;
        this.contentContainer = constraintLayout2;
        this.contentTextView = textView;
        this.correctionRecyclerView = recyclerView;
        this.grammarDetailsHeaderTextGradient = shapeableImageView;
        this.headerContainer = constraintLayout3;
        this.headerTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static GrammarDetailsItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GrammarDetailsItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.grammar_details_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GrammarDetailsItemBinding bind(View view) {
        int i = R.id.chevronIcon;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.contentContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.contentTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.correctionRecyclerView;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.grammarDetailsHeaderTextGradient;
                        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                        if (shapeableImageView != null) {
                            i = R.id.headerContainer;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout2 != null) {
                                i = R.id.headerTextView;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    return new GrammarDetailsItemBinding((ConstraintLayout) view, findChildViewById, constraintLayout, textView, recyclerView, shapeableImageView, constraintLayout2, textView2);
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
