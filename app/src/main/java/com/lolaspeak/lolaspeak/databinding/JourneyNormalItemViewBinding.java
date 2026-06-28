package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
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
public final class JourneyNormalItemViewBinding implements ViewBinding {
    public final View completedTick;
    public final View itemBorder;
    public final ConstraintLayout itemContainer;
    public final View itemImageBackground;
    public final CardView itemImageContainer;
    public final ImageView itemImageView;
    public final View logoBorder;
    private final ConstraintLayout rootView;
    public final LinearLayout startButton;
    public final ImageView startButtonLockIcon;
    public final TextView startButtonText;
    public final ImageView trailImageView;
    public final LinearLayout typeContainer;
    public final TextView typeTextView;

    private JourneyNormalItemViewBinding(ConstraintLayout constraintLayout, View view, View view2, ConstraintLayout constraintLayout2, View view3, CardView cardView, ImageView imageView, View view4, LinearLayout linearLayout, ImageView imageView2, TextView textView, ImageView imageView3, LinearLayout linearLayout2, TextView textView2) {
        this.rootView = constraintLayout;
        this.completedTick = view;
        this.itemBorder = view2;
        this.itemContainer = constraintLayout2;
        this.itemImageBackground = view3;
        this.itemImageContainer = cardView;
        this.itemImageView = imageView;
        this.logoBorder = view4;
        this.startButton = linearLayout;
        this.startButtonLockIcon = imageView2;
        this.startButtonText = textView;
        this.trailImageView = imageView3;
        this.typeContainer = linearLayout2;
        this.typeTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static JourneyNormalItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static JourneyNormalItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.journey_normal_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static JourneyNormalItemViewBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.completedTick;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.itemBorder))) != null) {
            i = R.id.itemContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.itemImageBackground))) != null) {
                i = R.id.itemImageContainer;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                if (cardView != null) {
                    i = R.id.itemImageView;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.logoBorder))) != null) {
                        i = R.id.startButton;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.startButtonLockIcon;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.startButtonText;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.trailImageView;
                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView3 != null) {
                                        i = R.id.typeContainer;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.typeTextView;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                return new JourneyNormalItemViewBinding((ConstraintLayout) view, findChildViewById4, findChildViewById, constraintLayout, findChildViewById2, cardView, imageView, findChildViewById3, linearLayout, imageView2, textView, imageView3, linearLayout2, textView2);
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
