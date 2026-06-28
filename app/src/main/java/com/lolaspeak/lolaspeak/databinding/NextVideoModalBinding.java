package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class NextVideoModalBinding implements ViewBinding {
    public final ProgressBar nextVideButtonProgress;
    public final ConstraintLayout nextVideoButtonContainer;
    public final ImageView nextVideoCoverImage;
    public final CardView nextVideoLogoContainer;
    public final TextView nextVideoName;
    public final BitmapShaderTextView nextVideoPackTitle;
    public final LinearLayout nextVideoPlayButton;
    public final LinearLayout playAgainButton;
    private final ConstraintLayout rootView;

    private NextVideoModalBinding(ConstraintLayout constraintLayout, ProgressBar progressBar, ConstraintLayout constraintLayout2, ImageView imageView, CardView cardView, TextView textView, BitmapShaderTextView bitmapShaderTextView, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = constraintLayout;
        this.nextVideButtonProgress = progressBar;
        this.nextVideoButtonContainer = constraintLayout2;
        this.nextVideoCoverImage = imageView;
        this.nextVideoLogoContainer = cardView;
        this.nextVideoName = textView;
        this.nextVideoPackTitle = bitmapShaderTextView;
        this.nextVideoPlayButton = linearLayout;
        this.playAgainButton = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static NextVideoModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NextVideoModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.next_video_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NextVideoModalBinding bind(View view) {
        int i = R.id.nextVideButtonProgress;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
        if (progressBar != null) {
            i = R.id.nextVideoButtonContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.nextVideoCoverImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.nextVideoLogoContainer;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                    if (cardView != null) {
                        i = R.id.nextVideoName;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.nextVideoPackTitle;
                            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                            if (bitmapShaderTextView != null) {
                                i = R.id.nextVideoPlayButton;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.playAgainButton;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        return new NextVideoModalBinding((ConstraintLayout) view, progressBar, constraintLayout, imageView, cardView, textView, bitmapShaderTextView, linearLayout, linearLayout2);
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
