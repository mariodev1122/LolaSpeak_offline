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
public final class WordsAchievementsItemBinding implements ViewBinding {
    public final TextView achievementCurrent;
    public final ImageView achievementLogo;
    public final TextView achievementTotal;
    public final ShapeableImageView completedImage;
    public final ShapeableImageView inProgressImage;
    public final TextView inProgressText;
    public final View progressBackgroundView;
    private final ConstraintLayout rootView;
    public final TextView slash;

    private WordsAchievementsItemBinding(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, ShapeableImageView shapeableImageView, ShapeableImageView shapeableImageView2, TextView textView3, View view, TextView textView4) {
        this.rootView = constraintLayout;
        this.achievementCurrent = textView;
        this.achievementLogo = imageView;
        this.achievementTotal = textView2;
        this.completedImage = shapeableImageView;
        this.inProgressImage = shapeableImageView2;
        this.inProgressText = textView3;
        this.progressBackgroundView = view;
        this.slash = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsAchievementsItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsAchievementsItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_achievements_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsAchievementsItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.achievementCurrent;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.achievementLogo;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.achievementTotal;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.completedImage;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                    if (shapeableImageView != null) {
                        i = R.id.inProgressImage;
                        ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                        if (shapeableImageView2 != null) {
                            i = R.id.inProgressText;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.progressBackgroundView))) != null) {
                                i = R.id.slash;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    return new WordsAchievementsItemBinding((ConstraintLayout) view, textView, imageView, textView2, shapeableImageView, shapeableImageView2, textView3, findChildViewById, textView4);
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
