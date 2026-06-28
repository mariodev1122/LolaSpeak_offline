package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class StatsRecyclerRowBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView statLabel;
    public final GradientProgress statProgress;
    public final TextView statValue;

    private StatsRecyclerRowBinding(LinearLayout linearLayout, TextView textView, GradientProgress gradientProgress, TextView textView2) {
        this.rootView = linearLayout;
        this.statLabel = textView;
        this.statProgress = gradientProgress;
        this.statValue = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static StatsRecyclerRowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static StatsRecyclerRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.stats_recycler_row, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static StatsRecyclerRowBinding bind(View view) {
        int i = R.id.statLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.statProgress;
            GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
            if (gradientProgress != null) {
                i = R.id.statValue;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new StatsRecyclerRowBinding((LinearLayout) view, textView, gradientProgress, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
