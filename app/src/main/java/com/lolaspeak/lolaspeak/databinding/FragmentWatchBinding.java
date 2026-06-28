package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class FragmentWatchBinding implements ViewBinding {
    public final EdgeToEdgeConstraintLayout loader;
    public final CircularProgressIndicator loaderProgress;
    private final FrameLayout rootView;
    public final RecyclerView watchRecycleView;

    private FragmentWatchBinding(FrameLayout frameLayout, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, CircularProgressIndicator circularProgressIndicator, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.loader = edgeToEdgeConstraintLayout;
        this.loaderProgress = circularProgressIndicator;
        this.watchRecycleView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentWatchBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentWatchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_watch, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentWatchBinding bind(View view) {
        int i = R.id.loader;
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (edgeToEdgeConstraintLayout != null) {
            i = R.id.loaderProgress;
            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
            if (circularProgressIndicator != null) {
                i = R.id.watchRecycleView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    return new FragmentWatchBinding((FrameLayout) view, edgeToEdgeConstraintLayout, circularProgressIndicator, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
