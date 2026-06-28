package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class PronunciationProgressComponentBinding implements ViewBinding {
    public final ProgressBar progressBar;
    public final BitmapShaderTextView progressLabel;
    private final FrameLayout rootView;

    private PronunciationProgressComponentBinding(FrameLayout frameLayout, ProgressBar progressBar, BitmapShaderTextView bitmapShaderTextView) {
        this.rootView = frameLayout;
        this.progressBar = progressBar;
        this.progressLabel = bitmapShaderTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static PronunciationProgressComponentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PronunciationProgressComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.pronunciation_progress_component, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PronunciationProgressComponentBinding bind(View view) {
        int i = R.id.progressBar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
        if (progressBar != null) {
            i = R.id.progressLabel;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                return new PronunciationProgressComponentBinding((FrameLayout) view, progressBar, bitmapShaderTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
