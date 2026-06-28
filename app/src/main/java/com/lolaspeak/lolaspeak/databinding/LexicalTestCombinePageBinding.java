package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class LexicalTestCombinePageBinding implements ViewBinding {
    public final ImageView firstImage;
    public final View firstImageBg;
    public final View firstImageClose;
    public final ConstraintLayout imagesContainer;
    public final RecyclerView optionsRecycler;
    public final View plusImage;
    private final ConstraintLayout rootView;
    public final ImageView secondImage;
    public final View secondImageBg;
    public final View secondImageClose;
    public final TextView singleText;
    public final TextView taskText;

    private LexicalTestCombinePageBinding(ConstraintLayout constraintLayout, ImageView imageView, View view, View view2, ConstraintLayout constraintLayout2, RecyclerView recyclerView, View view3, ImageView imageView2, View view4, View view5, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.firstImage = imageView;
        this.firstImageBg = view;
        this.firstImageClose = view2;
        this.imagesContainer = constraintLayout2;
        this.optionsRecycler = recyclerView;
        this.plusImage = view3;
        this.secondImage = imageView2;
        this.secondImageBg = view4;
        this.secondImageClose = view5;
        this.singleText = textView;
        this.taskText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LexicalTestCombinePageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LexicalTestCombinePageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.lexical_test_combine_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static LexicalTestCombinePageBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        int i = R.id.firstImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.firstImageBg))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.firstImageClose))) != null) {
            i = R.id.imagesContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.optionsRecycler;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.plusImage))) != null) {
                    i = R.id.secondImage;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.secondImageBg))) != null && (findChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.secondImageClose))) != null) {
                        i = R.id.singleText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.taskText;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new LexicalTestCombinePageBinding((ConstraintLayout) view, imageView, findChildViewById, findChildViewById2, constraintLayout, recyclerView, findChildViewById3, imageView2, findChildViewById4, findChildViewById5, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
