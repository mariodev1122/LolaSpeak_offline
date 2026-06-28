package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class LeaderboardResultMiddleOrDemotionBinding implements ViewBinding {
    public final TextView descriptionTextView;
    public final TextView leagueNameTextView;
    public final ImageView lowerLeagueImage;
    public final ImageView newLeagueImage;
    public final View redArrowIcon;
    private final ConstraintLayout rootView;
    public final BitmapShaderTextView titleTextView;
    public final ImageView upperLeagueImage;
    public final TextView wishTextView;

    private LeaderboardResultMiddleOrDemotionBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, View view, BitmapShaderTextView bitmapShaderTextView, ImageView imageView3, TextView textView3) {
        this.rootView = constraintLayout;
        this.descriptionTextView = textView;
        this.leagueNameTextView = textView2;
        this.lowerLeagueImage = imageView;
        this.newLeagueImage = imageView2;
        this.redArrowIcon = view;
        this.titleTextView = bitmapShaderTextView;
        this.upperLeagueImage = imageView3;
        this.wishTextView = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LeaderboardResultMiddleOrDemotionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LeaderboardResultMiddleOrDemotionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.leaderboard_result_middle_or_demotion, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static LeaderboardResultMiddleOrDemotionBinding bind(View view) {
        View findChildViewById;
        int i = R.id.descriptionTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.leagueNameTextView;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.lowerLeagueImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.newLeagueImage;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.redArrowIcon))) != null) {
                        i = R.id.titleTextView;
                        BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                        if (bitmapShaderTextView != null) {
                            i = R.id.upperLeagueImage;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null) {
                                i = R.id.wishTextView;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    return new LeaderboardResultMiddleOrDemotionBinding((ConstraintLayout) view, textView, textView2, imageView, imageView2, findChildViewById, bitmapShaderTextView, imageView3, textView3);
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
