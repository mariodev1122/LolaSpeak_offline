package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class ShortOnboardingLearnNewWordsPageBinding implements ViewBinding {
    public final ConstraintLayout edgeToEdgeContentContainer;
    public final Guideline middleGuideLine;
    private final ConstraintLayout rootView;
    public final TextView subtitle;
    public final BitmapShaderTextView title;
    public final TextureView videoTexture;

    private ShortOnboardingLearnNewWordsPageBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, TextView textView, BitmapShaderTextView bitmapShaderTextView, TextureView textureView) {
        this.rootView = constraintLayout;
        this.edgeToEdgeContentContainer = constraintLayout2;
        this.middleGuideLine = guideline;
        this.subtitle = textView;
        this.title = bitmapShaderTextView;
        this.videoTexture = textureView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ShortOnboardingLearnNewWordsPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShortOnboardingLearnNewWordsPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.short_onboarding_learn_new_words_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ShortOnboardingLearnNewWordsPageBinding bind(View view) {
        int i = R.id.edgeToEdgeContentContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.middleGuideLine;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.subtitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.title;
                    BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                    if (bitmapShaderTextView != null) {
                        i = R.id.videoTexture;
                        TextureView textureView = (TextureView) ViewBindings.findChildViewById(view, i);
                        if (textureView != null) {
                            return new ShortOnboardingLearnNewWordsPageBinding((ConstraintLayout) view, constraintLayout, guideline, textView, bitmapShaderTextView, textureView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
