package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class AchievementListItemBinding implements ViewBinding {
    public final TextView achievementCurrent;
    public final ImageView achievementLogo;
    public final GradientProgress achievementProgress;
    public final TextView achievementTotal;
    public final TextView achievementUnit;
    public final View progressBackgroundView;
    private final LinearLayout rootView;
    public final TextView slash;

    private AchievementListItemBinding(LinearLayout linearLayout, TextView textView, ImageView imageView, GradientProgress gradientProgress, TextView textView2, TextView textView3, View view, TextView textView4) {
        this.rootView = linearLayout;
        this.achievementCurrent = textView;
        this.achievementLogo = imageView;
        this.achievementProgress = gradientProgress;
        this.achievementTotal = textView2;
        this.achievementUnit = textView3;
        this.progressBackgroundView = view;
        this.slash = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static AchievementListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AchievementListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.achievement_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static AchievementListItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.achievementCurrent;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.achievementLogo;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.achievementProgress;
                GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                if (gradientProgress != null) {
                    i = R.id.achievementTotal;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.achievementUnit;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.progressBackgroundView))) != null) {
                            i = R.id.slash;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                return new AchievementListItemBinding((LinearLayout) view, textView, imageView, gradientProgress, textView2, textView3, findChildViewById, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
