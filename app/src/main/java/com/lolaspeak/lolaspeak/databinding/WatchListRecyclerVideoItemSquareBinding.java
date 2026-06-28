package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class WatchListRecyclerVideoItemSquareBinding implements ViewBinding {
    public final View itemCompletedTick;
    public final ConstraintLayout itemContainer;
    public final ShapeableImageView itemImageView;
    public final View itemLock;
    public final View logoBorder;
    private final RelativeLayout rootView;
    public final View space16;

    private WatchListRecyclerVideoItemSquareBinding(RelativeLayout relativeLayout, View view, ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, View view2, View view3, View view4) {
        this.rootView = relativeLayout;
        this.itemCompletedTick = view;
        this.itemContainer = constraintLayout;
        this.itemImageView = shapeableImageView;
        this.itemLock = view2;
        this.logoBorder = view3;
        this.space16 = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static WatchListRecyclerVideoItemSquareBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WatchListRecyclerVideoItemSquareBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.watch_list_recycler_video_item_square, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WatchListRecyclerVideoItemSquareBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.itemCompletedTick;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null) {
            i = R.id.itemContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.itemImageView;
                ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                if (shapeableImageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.itemLock))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.logoBorder))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.space16))) != null) {
                    return new WatchListRecyclerVideoItemSquareBinding((RelativeLayout) view, findChildViewById4, constraintLayout, shapeableImageView, findChildViewById, findChildViewById2, findChildViewById3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
