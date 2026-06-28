package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class RecommendedWatchVideoItemBinding implements ViewBinding {
    public final ImageView coverImage;
    public final Guideline middleGuideLine;
    private final ConstraintLayout rootView;
    public final LinearLayout startButton;
    public final ImageView startButtonLockIcon;
    public final TextView startButtonText;
    public final TextureView videoTexture;
    public final TextView watchPackTitle;
    public final TextView watchVideoTitle;

    private RecommendedWatchVideoItemBinding(ConstraintLayout constraintLayout, ImageView imageView, Guideline guideline, LinearLayout linearLayout, ImageView imageView2, TextView textView, TextureView textureView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.coverImage = imageView;
        this.middleGuideLine = guideline;
        this.startButton = linearLayout;
        this.startButtonLockIcon = imageView2;
        this.startButtonText = textView;
        this.videoTexture = textureView;
        this.watchPackTitle = textView2;
        this.watchVideoTitle = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static RecommendedWatchVideoItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RecommendedWatchVideoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.recommended_watch_video_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static RecommendedWatchVideoItemBinding bind(View view) {
        int i = R.id.coverImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.middleGuideLine;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.startButton;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.startButtonLockIcon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.startButtonText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.videoTexture;
                            TextureView textureView = (TextureView) ViewBindings.findChildViewById(view, i);
                            if (textureView != null) {
                                i = R.id.watchPackTitle;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.watchVideoTitle;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        return new RecommendedWatchVideoItemBinding((ConstraintLayout) view, imageView, guideline, linearLayout, imageView2, textView, textureView, textView2, textView3);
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
