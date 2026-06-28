package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class ShortOnboardingProgressGrowPageBinding implements ViewBinding {
    public final ConstraintLayout edgeToEdgeContentContainer;
    private final ConstraintLayout rootView;
    public final BitmapShaderTextView title;
    public final TextureView videoTexture;

    private ShortOnboardingProgressGrowPageBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, BitmapShaderTextView bitmapShaderTextView, TextureView textureView) {
        this.rootView = constraintLayout;
        this.edgeToEdgeContentContainer = constraintLayout2;
        this.title = bitmapShaderTextView;
        this.videoTexture = textureView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ShortOnboardingProgressGrowPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShortOnboardingProgressGrowPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.short_onboarding_progress_grow_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ShortOnboardingProgressGrowPageBinding bind(View view) {
        int i = R.id.edgeToEdgeContentContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.title;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                i = R.id.videoTexture;
                TextureView textureView = (TextureView) ViewBindings.findChildViewById(view, i);
                if (textureView != null) {
                    return new ShortOnboardingProgressGrowPageBinding((ConstraintLayout) view, constraintLayout, bitmapShaderTextView, textureView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
