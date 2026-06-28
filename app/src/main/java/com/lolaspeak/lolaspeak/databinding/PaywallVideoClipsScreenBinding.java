package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class PaywallVideoClipsScreenBinding implements ViewBinding {
    public final LinearLayout interactiveVideoHeader;
    public final SurfaceView interactiveVideoSurfaceView;
    public final LinearLayout pronunciationPracticeHeader;
    public final SurfaceView pronunciationPracticeSurfaceView;
    private final ConstraintLayout rootView;
    public final LinearLayout speakingPracticeHeader;
    public final SurfaceView speakingPracticeSurfaceView;

    private PaywallVideoClipsScreenBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, SurfaceView surfaceView, LinearLayout linearLayout2, SurfaceView surfaceView2, LinearLayout linearLayout3, SurfaceView surfaceView3) {
        this.rootView = constraintLayout;
        this.interactiveVideoHeader = linearLayout;
        this.interactiveVideoSurfaceView = surfaceView;
        this.pronunciationPracticeHeader = linearLayout2;
        this.pronunciationPracticeSurfaceView = surfaceView2;
        this.speakingPracticeHeader = linearLayout3;
        this.speakingPracticeSurfaceView = surfaceView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PaywallVideoClipsScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaywallVideoClipsScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.paywall_video_clips_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PaywallVideoClipsScreenBinding bind(View view) {
        int i = R.id.interactiveVideoHeader;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.interactiveVideoSurfaceView;
            SurfaceView surfaceView = (SurfaceView) ViewBindings.findChildViewById(view, i);
            if (surfaceView != null) {
                i = R.id.pronunciationPracticeHeader;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.pronunciationPracticeSurfaceView;
                    SurfaceView surfaceView2 = (SurfaceView) ViewBindings.findChildViewById(view, i);
                    if (surfaceView2 != null) {
                        i = R.id.speakingPracticeHeader;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout3 != null) {
                            i = R.id.speakingPracticeSurfaceView;
                            SurfaceView surfaceView3 = (SurfaceView) ViewBindings.findChildViewById(view, i);
                            if (surfaceView3 != null) {
                                return new PaywallVideoClipsScreenBinding((ConstraintLayout) view, linearLayout, surfaceView, linearLayout2, surfaceView2, linearLayout3, surfaceView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
