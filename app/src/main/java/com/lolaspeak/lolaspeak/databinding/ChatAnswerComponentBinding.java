package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ArcProgress;

/* loaded from: classes3.dex */
public final class ChatAnswerComponentBinding implements ViewBinding {
    public final LottieAnimationView actionAnimation;
    public final ConstraintLayout actionButton;
    public final ImageView actionIconCancel;
    public final ImageView actionIconMic;
    public final ProgressBar actionIconProgress;
    public final ArcProgress arcProgress;
    private final View rootView;
    public final View sendButton;

    private ChatAnswerComponentBinding(View view, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ProgressBar progressBar, ArcProgress arcProgress, View view2) {
        this.rootView = view;
        this.actionAnimation = lottieAnimationView;
        this.actionButton = constraintLayout;
        this.actionIconCancel = imageView;
        this.actionIconMic = imageView2;
        this.actionIconProgress = progressBar;
        this.arcProgress = arcProgress;
        this.sendButton = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static ChatAnswerComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.chat_answer_component, viewGroup);
        return bind(viewGroup);
    }

    public static ChatAnswerComponentBinding bind(View view) {
        View findChildViewById;
        int i = R.id.actionAnimation;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
        if (lottieAnimationView != null) {
            i = R.id.actionButton;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.actionIconCancel;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.actionIconMic;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.actionIconProgress;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                        if (progressBar != null) {
                            i = R.id.arcProgress;
                            ArcProgress arcProgress = (ArcProgress) ViewBindings.findChildViewById(view, i);
                            if (arcProgress != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.sendButton))) != null) {
                                return new ChatAnswerComponentBinding(view, lottieAnimationView, constraintLayout, imageView, imageView2, progressBar, arcProgress, findChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
