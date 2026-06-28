package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class ResultHintBalloonContentBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final ConstraintLayout grammarButton;
    public final ImageView grammarButtonIcon;
    public final BitmapShaderTextView grammarButtonText;
    public final TextView hintText;
    public final BitmapShaderTextView hintTitle;
    public final FrameLayout hintTitleContainer;
    public final LottieAnimationView playButton;
    private final ConstraintLayout rootView;

    private ResultHintBalloonContentBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ConstraintLayout constraintLayout2, ImageView imageView, BitmapShaderTextView bitmapShaderTextView, TextView textView, BitmapShaderTextView bitmapShaderTextView2, FrameLayout frameLayout, LottieAnimationView lottieAnimationView) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.grammarButton = constraintLayout2;
        this.grammarButtonIcon = imageView;
        this.grammarButtonText = bitmapShaderTextView;
        this.hintText = textView;
        this.hintTitle = bitmapShaderTextView2;
        this.hintTitleContainer = frameLayout;
        this.playButton = lottieAnimationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ResultHintBalloonContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResultHintBalloonContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.result_hint_balloon_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ResultHintBalloonContentBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.grammarButton;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.grammarButtonIcon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.grammarButtonText;
                    BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                    if (bitmapShaderTextView != null) {
                        i = R.id.hintText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.hintTitle;
                            BitmapShaderTextView bitmapShaderTextView2 = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                            if (bitmapShaderTextView2 != null) {
                                i = R.id.hintTitleContainer;
                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout != null) {
                                    i = R.id.playButton;
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                    if (lottieAnimationView != null) {
                                        return new ResultHintBalloonContentBinding((ConstraintLayout) view, imageButton, constraintLayout, imageView, bitmapShaderTextView, textView, bitmapShaderTextView2, frameLayout, lottieAnimationView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
