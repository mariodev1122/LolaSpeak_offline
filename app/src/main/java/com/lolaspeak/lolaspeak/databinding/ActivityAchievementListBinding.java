package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityAchievementListBinding implements ViewBinding {
    public final RecyclerView awardsRecyclerView;
    private final AlphaGradientConstraintLayout rootView;

    private ActivityAchievementListBinding(AlphaGradientConstraintLayout alphaGradientConstraintLayout, RecyclerView recyclerView) {
        this.rootView = alphaGradientConstraintLayout;
        this.awardsRecyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public AlphaGradientConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityAchievementListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityAchievementListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_achievement_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityAchievementListBinding bind(View view) {
        int i = R.id.awardsRecyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            return new ActivityAchievementListBinding((AlphaGradientConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
