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
public final class LeaderboardResultPromotionBinding implements ViewBinding {
    public final ImageView avatarImage;
    public final TextView descriptionTextView;
    public final ImageView newLeagueImage;
    public final TextView placeTextView;
    private final ConstraintLayout rootView;
    public final ImageView starImage;
    public final BitmapShaderTextView titleTextView;
    public final LinearLayout userContainer;
    public final TextView wishTextView;

    private LeaderboardResultPromotionBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2, ImageView imageView3, BitmapShaderTextView bitmapShaderTextView, LinearLayout linearLayout, TextView textView3) {
        this.rootView = constraintLayout;
        this.avatarImage = imageView;
        this.descriptionTextView = textView;
        this.newLeagueImage = imageView2;
        this.placeTextView = textView2;
        this.starImage = imageView3;
        this.titleTextView = bitmapShaderTextView;
        this.userContainer = linearLayout;
        this.wishTextView = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LeaderboardResultPromotionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LeaderboardResultPromotionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.leaderboard_result_promotion, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static LeaderboardResultPromotionBinding bind(View view) {
        int i = R.id.avatarImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.descriptionTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.newLeagueImage;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.placeTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.starImage;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView3 != null) {
                            i = R.id.titleTextView;
                            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                            if (bitmapShaderTextView != null) {
                                i = R.id.userContainer;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.wishTextView;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        return new LeaderboardResultPromotionBinding((ConstraintLayout) view, imageView, textView, imageView2, textView2, imageView3, bitmapShaderTextView, linearLayout, textView3);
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
