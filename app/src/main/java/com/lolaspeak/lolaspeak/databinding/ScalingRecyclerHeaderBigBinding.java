package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ScalingHeaderView;

/* loaded from: classes3.dex */
public final class ScalingRecyclerHeaderBigBinding implements ViewBinding {
    public final ScalingHeaderView headerView;
    private final ScalingHeaderView rootView;

    private ScalingRecyclerHeaderBigBinding(ScalingHeaderView scalingHeaderView, ScalingHeaderView scalingHeaderView2) {
        this.rootView = scalingHeaderView;
        this.headerView = scalingHeaderView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScalingHeaderView getRoot() {
        return this.rootView;
    }

    public static ScalingRecyclerHeaderBigBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScalingRecyclerHeaderBigBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.scaling_recycler_header_big, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScalingRecyclerHeaderBigBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ScalingHeaderView scalingHeaderView = (ScalingHeaderView) view;
        return new ScalingRecyclerHeaderBigBinding(scalingHeaderView, scalingHeaderView);
    }
}
