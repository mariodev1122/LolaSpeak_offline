package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ShimmerLayout;

/* loaded from: classes3.dex */
public final class SpeakHeaderAiContentSkeletonBinding implements ViewBinding {
    public final View cover;
    public final View line1;
    public final View line2;
    public final View line3;
    private final ShimmerLayout rootView;

    private SpeakHeaderAiContentSkeletonBinding(ShimmerLayout shimmerLayout, View view, View view2, View view3, View view4) {
        this.rootView = shimmerLayout;
        this.cover = view;
        this.line1 = view2;
        this.line2 = view3;
        this.line3 = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ShimmerLayout getRoot() {
        return this.rootView;
    }

    public static SpeakHeaderAiContentSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SpeakHeaderAiContentSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.speak_header_ai_content_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SpeakHeaderAiContentSkeletonBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.cover;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.line2))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.line3))) != null) {
            return new SpeakHeaderAiContentSkeletonBinding((ShimmerLayout) view, findChildViewById4, findChildViewById, findChildViewById2, findChildViewById3);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
