package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.modules.achievement.components.AchievementComponent;

/* loaded from: classes3.dex */
public final class ActivityAchievementBinding implements ViewBinding {
    public final AchievementComponent achievementComponent;
    public final ImageButton closeButton;
    public final TextView noThanksTextView;
    private final EdgeToEdgeConstraintLayout rootView;
    public final LinearLayout shareButton;

    private ActivityAchievementBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, AchievementComponent achievementComponent, ImageButton imageButton, TextView textView, LinearLayout linearLayout) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.achievementComponent = achievementComponent;
        this.closeButton = imageButton;
        this.noThanksTextView = textView;
        this.shareButton = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityAchievementBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityAchievementBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_achievement, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityAchievementBinding bind(View view) {
        int i = R.id.achievementComponent;
        AchievementComponent achievementComponent = (AchievementComponent) ViewBindings.findChildViewById(view, i);
        if (achievementComponent != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.noThanksTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.shareButton;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        return new ActivityAchievementBinding((EdgeToEdgeConstraintLayout) view, achievementComponent, imageButton, textView, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
