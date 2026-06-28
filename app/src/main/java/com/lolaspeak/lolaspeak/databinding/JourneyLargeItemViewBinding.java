package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class JourneyLargeItemViewBinding implements ViewBinding {
    public final TextView completionsText;
    public final CardView itemImageContainer;
    public final ImageView itemImageView;
    private final ConstraintLayout rootView;
    public final ImageView starsImage;
    public final LinearLayout startButton;
    public final ImageView startButtonLockIcon;
    public final TextView startButtonText;
    public final TextView timerTextView;
    public final ImageView trailImageView;
    public final TextView typeTextView;
    public final TextureView videoTexture;

    private JourneyLargeItemViewBinding(ConstraintLayout constraintLayout, TextView textView, CardView cardView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, ImageView imageView3, TextView textView2, TextView textView3, ImageView imageView4, TextView textView4, TextureView textureView) {
        this.rootView = constraintLayout;
        this.completionsText = textView;
        this.itemImageContainer = cardView;
        this.itemImageView = imageView;
        this.starsImage = imageView2;
        this.startButton = linearLayout;
        this.startButtonLockIcon = imageView3;
        this.startButtonText = textView2;
        this.timerTextView = textView3;
        this.trailImageView = imageView4;
        this.typeTextView = textView4;
        this.videoTexture = textureView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static JourneyLargeItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static JourneyLargeItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.journey_large_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static JourneyLargeItemViewBinding bind(View view) {
        int i = R.id.completionsText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.itemImageContainer;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.itemImageView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.starsImage;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.startButton;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.startButtonLockIcon;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null) {
                                i = R.id.startButtonText;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.timerTextView;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.trailImageView;
                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView4 != null) {
                                            i = R.id.typeTextView;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.videoTexture;
                                                TextureView textureView = (TextureView) ViewBindings.findChildViewById(view, i);
                                                if (textureView != null) {
                                                    return new JourneyLargeItemViewBinding((ConstraintLayout) view, textView, cardView, imageView, imageView2, linearLayout, imageView3, textView2, textView3, imageView4, textView4, textureView);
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
