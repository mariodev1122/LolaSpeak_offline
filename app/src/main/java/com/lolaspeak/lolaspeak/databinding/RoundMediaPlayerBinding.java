package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class RoundMediaPlayerBinding implements ViewBinding {
    public final LottieAnimationView audioAnimation;
    public final ImageView coverImage;
    public final FrameLayout pauseOverlay;
    public final FrameLayout pauseOverlayBackground;
    public final CircularProgressIndicator playerProgress;
    public final TextureView playerTextureView;
    private final View rootView;

    private RoundMediaPlayerBinding(View view, LottieAnimationView lottieAnimationView, ImageView imageView, FrameLayout frameLayout, FrameLayout frameLayout2, CircularProgressIndicator circularProgressIndicator, TextureView textureView) {
        this.rootView = view;
        this.audioAnimation = lottieAnimationView;
        this.coverImage = imageView;
        this.pauseOverlay = frameLayout;
        this.pauseOverlayBackground = frameLayout2;
        this.playerProgress = circularProgressIndicator;
        this.playerTextureView = textureView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static RoundMediaPlayerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.round_media_player, viewGroup);
        return bind(viewGroup);
    }

    public static RoundMediaPlayerBinding bind(View view) {
        int i = R.id.audioAnimation;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
        if (lottieAnimationView != null) {
            i = R.id.coverImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.pauseOverlay;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.pauseOverlayBackground;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout2 != null) {
                        i = R.id.playerProgress;
                        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
                        if (circularProgressIndicator != null) {
                            i = R.id.playerTextureView;
                            TextureView textureView = (TextureView) ViewBindings.findChildViewById(view, i);
                            if (textureView != null) {
                                return new RoundMediaPlayerBinding(view, lottieAnimationView, imageView, frameLayout, frameLayout2, circularProgressIndicator, textureView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
