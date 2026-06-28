package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class LeaderboardResultTopThreeBinding implements ViewBinding {
    public final ImageView avatarImage;
    public final ImageView crownImage;
    public final TextView descriptionTextView;
    public final View placeIcon;
    public final TextView placeTextView;
    private final ConstraintLayout rootView;
    public final ImageView starImage;
    public final View starImageAnchor;
    public final BitmapShaderTextView titleTextView;
    public final LinearLayout userContainer;

    private LeaderboardResultTopThreeBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, View view, TextView textView2, ImageView imageView3, View view2, BitmapShaderTextView bitmapShaderTextView, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.avatarImage = imageView;
        this.crownImage = imageView2;
        this.descriptionTextView = textView;
        this.placeIcon = view;
        this.placeTextView = textView2;
        this.starImage = imageView3;
        this.starImageAnchor = view2;
        this.titleTextView = bitmapShaderTextView;
        this.userContainer = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LeaderboardResultTopThreeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LeaderboardResultTopThreeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.leaderboard_result_top_three, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static LeaderboardResultTopThreeBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.avatarImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.crownImage;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.descriptionTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.placeIcon))) != null) {
                    i = R.id.placeTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.starImage;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView3 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.starImageAnchor))) != null) {
                            i = R.id.titleTextView;
                            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                            if (bitmapShaderTextView != null) {
                                i = R.id.userContainer;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    return new LeaderboardResultTopThreeBinding((ConstraintLayout) view, imageView, imageView2, textView, findChildViewById, textView2, imageView3, findChildViewById2, bitmapShaderTextView, linearLayout);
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
