package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ShimmerLayout;

/* loaded from: classes3.dex */
public final class ChatUserInputHintBinding implements ViewBinding {
    public final View line1;
    public final View line2;
    private final ConstraintLayout rootView;
    public final TextView userInputExtraHintTextView;
    public final LinearLayout userInputHintButton;
    public final View userInputHintButtonChevron;
    public final ShapeableImageView userInputHintExpandedBackground;
    public final ShimmerLayout userInputHintSkeleton;
    public final TextView userInputHintTextView;

    private ChatUserInputHintBinding(ConstraintLayout constraintLayout, View view, View view2, TextView textView, LinearLayout linearLayout, View view3, ShapeableImageView shapeableImageView, ShimmerLayout shimmerLayout, TextView textView2) {
        this.rootView = constraintLayout;
        this.line1 = view;
        this.line2 = view2;
        this.userInputExtraHintTextView = textView;
        this.userInputHintButton = linearLayout;
        this.userInputHintButtonChevron = view3;
        this.userInputHintExpandedBackground = shapeableImageView;
        this.userInputHintSkeleton = shimmerLayout;
        this.userInputHintTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ChatUserInputHintBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatUserInputHintBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_user_input_hint, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatUserInputHintBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.line1;
        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line2))) != null) {
            i = R.id.userInputExtraHintTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.userInputHintButton;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.userInputHintButtonChevron))) != null) {
                    i = R.id.userInputHintExpandedBackground;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                    if (shapeableImageView != null) {
                        i = R.id.userInputHintSkeleton;
                        ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                        if (shimmerLayout != null) {
                            i = R.id.userInputHintTextView;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new ChatUserInputHintBinding((ConstraintLayout) view, findChildViewById3, findChildViewById, textView, linearLayout, findChildViewById2, shapeableImageView, shimmerLayout, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
