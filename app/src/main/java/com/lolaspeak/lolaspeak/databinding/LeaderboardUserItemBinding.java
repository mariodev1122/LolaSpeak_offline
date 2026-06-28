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
public final class LeaderboardUserItemBinding implements ViewBinding {
    public final ShapeableImageView avatarView;
    public final View gradientBackgroundView;
    public final ShapeableImageView itemBackgroundImage;
    public final TextView nameTextView;
    public final View placeIcon;
    public final TextView placeTextView;
    private final ConstraintLayout rootView;
    public final TextView xpTextView;

    private LeaderboardUserItemBinding(ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, View view, ShapeableImageView shapeableImageView2, TextView textView, View view2, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.avatarView = shapeableImageView;
        this.gradientBackgroundView = view;
        this.itemBackgroundImage = shapeableImageView2;
        this.nameTextView = textView;
        this.placeIcon = view2;
        this.placeTextView = textView2;
        this.xpTextView = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LeaderboardUserItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LeaderboardUserItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.leaderboard_user_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static LeaderboardUserItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.avatarView;
        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
        if (shapeableImageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.gradientBackgroundView))) != null) {
            i = R.id.itemBackgroundImage;
            ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
            if (shapeableImageView2 != null) {
                i = R.id.nameTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.placeIcon))) != null) {
                    i = R.id.placeTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.xpTextView;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            return new LeaderboardUserItemBinding((ConstraintLayout) view, shapeableImageView, findChildViewById, shapeableImageView2, textView, findChildViewById2, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
