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

/* loaded from: classes3.dex */
public final class ChatFreeSpeakingPartnerMessageBinding implements ViewBinding {
    public final ImageButton favoritesButton;
    public final TextView messageTextView;
    public final LottieAnimationView messageWaveAnimation;
    public final FrameLayout messageWaveContainer;
    public final ImageView messageWaveImage;
    public final ImageView partnerImage;
    public final FrameLayout partnerImageContainer;
    public final LottieAnimationView playMediaAnimation;
    public final FrameLayout playMediaButton;
    public final ImageView playMediaImage;
    private final ConstraintLayout rootView;
    public final ConstraintLayout textMessageButtonsContainer;
    public final ConstraintLayout textMessageContainer;
    public final LottieAnimationView translateAnimation;
    public final FrameLayout translateButton;
    public final TextView translationTextView;

    private ChatFreeSpeakingPartnerMessageBinding(ConstraintLayout constraintLayout, ImageButton imageButton, TextView textView, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, FrameLayout frameLayout2, LottieAnimationView lottieAnimationView2, FrameLayout frameLayout3, ImageView imageView3, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, LottieAnimationView lottieAnimationView3, FrameLayout frameLayout4, TextView textView2) {
        this.rootView = constraintLayout;
        this.favoritesButton = imageButton;
        this.messageTextView = textView;
        this.messageWaveAnimation = lottieAnimationView;
        this.messageWaveContainer = frameLayout;
        this.messageWaveImage = imageView;
        this.partnerImage = imageView2;
        this.partnerImageContainer = frameLayout2;
        this.playMediaAnimation = lottieAnimationView2;
        this.playMediaButton = frameLayout3;
        this.playMediaImage = imageView3;
        this.textMessageButtonsContainer = constraintLayout2;
        this.textMessageContainer = constraintLayout3;
        this.translateAnimation = lottieAnimationView3;
        this.translateButton = frameLayout4;
        this.translationTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ChatFreeSpeakingPartnerMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatFreeSpeakingPartnerMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_free_speaking_partner_message, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatFreeSpeakingPartnerMessageBinding bind(View view) {
        int i = R.id.favoritesButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.messageTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.messageWaveAnimation;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                if (lottieAnimationView != null) {
                    i = R.id.messageWaveContainer;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.messageWaveImage;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.partnerImage;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.partnerImageContainer;
                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout2 != null) {
                                    i = R.id.playMediaAnimation;
                                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                    if (lottieAnimationView2 != null) {
                                        i = R.id.playMediaButton;
                                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout3 != null) {
                                            i = R.id.playMediaImage;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView3 != null) {
                                                i = R.id.textMessageButtonsContainer;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                if (constraintLayout != null) {
                                                    i = R.id.textMessageContainer;
                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                    if (constraintLayout2 != null) {
                                                        i = R.id.translateAnimation;
                                                        LottieAnimationView lottieAnimationView3 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                        if (lottieAnimationView3 != null) {
                                                            i = R.id.translateButton;
                                                            FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                            if (frameLayout4 != null) {
                                                                i = R.id.translationTextView;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView2 != null) {
                                                                    return new ChatFreeSpeakingPartnerMessageBinding((ConstraintLayout) view, imageButton, textView, lottieAnimationView, frameLayout, imageView, imageView2, frameLayout2, lottieAnimationView2, frameLayout3, imageView3, constraintLayout, constraintLayout2, lottieAnimationView3, frameLayout4, textView2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
