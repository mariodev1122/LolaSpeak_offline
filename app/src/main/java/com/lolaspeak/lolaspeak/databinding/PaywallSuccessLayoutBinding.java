package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class PaywallSuccessLayoutBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final Button startButton;
    public final FrameLayout successLoader;
    public final CircularProgressIndicator successLoaderProgress;
    public final SurfaceView successVideoView;

    private PaywallSuccessLayoutBinding(ConstraintLayout constraintLayout, Button button, FrameLayout frameLayout, CircularProgressIndicator circularProgressIndicator, SurfaceView surfaceView) {
        this.rootView = constraintLayout;
        this.startButton = button;
        this.successLoader = frameLayout;
        this.successLoaderProgress = circularProgressIndicator;
        this.successVideoView = surfaceView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PaywallSuccessLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaywallSuccessLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.paywall_success_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PaywallSuccessLayoutBinding bind(View view) {
        int i = R.id.startButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.successLoader;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.successLoaderProgress;
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
                if (circularProgressIndicator != null) {
                    i = R.id.successVideoView;
                    SurfaceView surfaceView = (SurfaceView) ViewBindings.findChildViewById(view, i);
                    if (surfaceView != null) {
                        return new PaywallSuccessLayoutBinding((ConstraintLayout) view, button, frameLayout, circularProgressIndicator, surfaceView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
