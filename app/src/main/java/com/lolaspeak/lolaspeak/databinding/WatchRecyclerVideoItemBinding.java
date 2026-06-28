package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class WatchRecyclerVideoItemBinding implements ViewBinding {
    public final View arrowView;
    public final View itemCompletedTick;
    public final ShapeableImageView itemImageView;
    public final View itemLock;
    public final TextView itemTitleView;
    public final View logoBorder;
    private final ConstraintLayout rootView;
    public final View space24;

    private WatchRecyclerVideoItemBinding(ConstraintLayout constraintLayout, View view, View view2, ShapeableImageView shapeableImageView, View view3, TextView textView, View view4, View view5) {
        this.rootView = constraintLayout;
        this.arrowView = view;
        this.itemCompletedTick = view2;
        this.itemImageView = shapeableImageView;
        this.itemLock = view3;
        this.itemTitleView = textView;
        this.logoBorder = view4;
        this.space24 = view5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WatchRecyclerVideoItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WatchRecyclerVideoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.watch_recycler_video_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WatchRecyclerVideoItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.arrowView;
        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById5 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.itemCompletedTick))) != null) {
            i = R.id.itemImageView;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
            if (shapeableImageView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.itemLock))) != null) {
                i = R.id.itemTitleView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.logoBorder))) != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.space24))) != null) {
                    return new WatchRecyclerVideoItemBinding((ConstraintLayout) view, findChildViewById5, findChildViewById, shapeableImageView, findChildViewById2, textView, findChildViewById3, findChildViewById4);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
