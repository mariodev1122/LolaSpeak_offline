package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class ScalingHeaderViewBigBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final BitmapShaderTextView titleTextView;

    private ScalingHeaderViewBigBinding(FrameLayout frameLayout, BitmapShaderTextView bitmapShaderTextView) {
        this.rootView = frameLayout;
        this.titleTextView = bitmapShaderTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ScalingHeaderViewBigBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScalingHeaderViewBigBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.scaling_header_view_big, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScalingHeaderViewBigBinding bind(View view) {
        int i = R.id.titleTextView;
        BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
        if (bitmapShaderTextView != null) {
            return new ScalingHeaderViewBigBinding((FrameLayout) view, bitmapShaderTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
