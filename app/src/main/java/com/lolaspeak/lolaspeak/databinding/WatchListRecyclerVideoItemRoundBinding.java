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

/* loaded from: classes3.dex */
public final class WatchListRecyclerVideoItemRoundBinding implements ViewBinding {
    public final ImageView bottomLineView;
    public final ImageView chevron;
    public final View itemCompletedTick;
    public final TextView itemDurationView;
    public final ShapeableImageView itemImageView;
    public final View itemLock;
    public final TextView itemTitleView;
    public final View logoBorder;
    private final ConstraintLayout rootView;
    public final ImageView topLineView;

    private WatchListRecyclerVideoItemRoundBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, View view, TextView textView, ShapeableImageView shapeableImageView, View view2, TextView textView2, View view3, ImageView imageView3) {
        this.rootView = constraintLayout;
        this.bottomLineView = imageView;
        this.chevron = imageView2;
        this.itemCompletedTick = view;
        this.itemDurationView = textView;
        this.itemImageView = shapeableImageView;
        this.itemLock = view2;
        this.itemTitleView = textView2;
        this.logoBorder = view3;
        this.topLineView = imageView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WatchListRecyclerVideoItemRoundBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WatchListRecyclerVideoItemRoundBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.watch_list_recycler_video_item_round, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WatchListRecyclerVideoItemRoundBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.bottomLineView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.chevron;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.itemCompletedTick))) != null) {
                i = R.id.itemDurationView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.itemImageView;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                    if (shapeableImageView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.itemLock))) != null) {
                        i = R.id.itemTitleView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.logoBorder))) != null) {
                            i = R.id.topLineView;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null) {
                                return new WatchListRecyclerVideoItemRoundBinding((ConstraintLayout) view, imageView, imageView2, findChildViewById, textView, shapeableImageView, findChildViewById2, textView2, findChildViewById3, imageView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
