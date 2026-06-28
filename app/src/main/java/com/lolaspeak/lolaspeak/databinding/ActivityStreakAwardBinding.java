package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityStreakAwardBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final TextView congratulationsSubtitle;
    public final Button continueButton;
    public final ShapeableImageView giftImageView;
    public final TextView giftTextView;
    public final Guideline middleGuideLine;
    private final EdgeToEdgeConstraintLayout rootView;
    public final ImageView starImage;
    public final ImageView streakDayImage;
    public final TextView streakDayText;

    private ActivityStreakAwardBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, TextView textView, Button button, ShapeableImageView shapeableImageView, TextView textView2, Guideline guideline, ImageView imageView, ImageView imageView2, TextView textView3) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.congratulationsSubtitle = textView;
        this.continueButton = button;
        this.giftImageView = shapeableImageView;
        this.giftTextView = textView2;
        this.middleGuideLine = guideline;
        this.starImage = imageView;
        this.streakDayImage = imageView2;
        this.streakDayText = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityStreakAwardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityStreakAwardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_streak_award, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityStreakAwardBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.congratulationsSubtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.continueButton;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    i = R.id.giftImageView;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                    if (shapeableImageView != null) {
                        i = R.id.giftTextView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.middleGuideLine;
                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                            if (guideline != null) {
                                i = R.id.starImage;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.streakDayImage;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.streakDayText;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            return new ActivityStreakAwardBinding((EdgeToEdgeConstraintLayout) view, imageButton, textView, button, shapeableImageView, textView2, guideline, imageView, imageView2, textView3);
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
