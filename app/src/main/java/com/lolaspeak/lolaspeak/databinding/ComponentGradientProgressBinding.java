package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ComponentGradientProgressBinding implements ViewBinding {
    public final View gradient;
    public final CardView gradientProgressBackground;
    public final FrameLayout gradientProgressContainer;
    public final CardView gradientProgressProgress;
    private final FrameLayout rootView;

    private ComponentGradientProgressBinding(FrameLayout frameLayout, View view, CardView cardView, FrameLayout frameLayout2, CardView cardView2) {
        this.rootView = frameLayout;
        this.gradient = view;
        this.gradientProgressBackground = cardView;
        this.gradientProgressContainer = frameLayout2;
        this.gradientProgressProgress = cardView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ComponentGradientProgressBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ComponentGradientProgressBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.component_gradient_progress, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ComponentGradientProgressBinding bind(View view) {
        int i = R.id.gradient;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.gradientProgressBackground;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i = R.id.gradientProgressProgress;
                CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i);
                if (cardView2 != null) {
                    return new ComponentGradientProgressBinding(frameLayout, findChildViewById, cardView, frameLayout, cardView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
