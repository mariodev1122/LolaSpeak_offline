package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class JourneyLockedItemHintBinding implements ViewBinding {
    public final TextView availableInTextView;
    public final BottomSheetDragHandleView dragHandle;
    public final ImageView icon;
    public final TextView learnWithNoLimitsTextView;
    private final ConstraintLayout rootView;
    public final ImageView startButtonLockIcon;
    public final TextView startButtonText;
    public final TextView timerTextView;
    public final LinearLayout unlockButton;

    private JourneyLockedItemHintBinding(ConstraintLayout constraintLayout, TextView textView, BottomSheetDragHandleView bottomSheetDragHandleView, ImageView imageView, TextView textView2, ImageView imageView2, TextView textView3, TextView textView4, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.availableInTextView = textView;
        this.dragHandle = bottomSheetDragHandleView;
        this.icon = imageView;
        this.learnWithNoLimitsTextView = textView2;
        this.startButtonLockIcon = imageView2;
        this.startButtonText = textView3;
        this.timerTextView = textView4;
        this.unlockButton = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static JourneyLockedItemHintBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static JourneyLockedItemHintBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.journey_locked_item_hint, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static JourneyLockedItemHintBinding bind(View view) {
        int i = R.id.availableInTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.dragHandle;
            BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) ViewBindings.findChildViewById(view, i);
            if (bottomSheetDragHandleView != null) {
                i = R.id.icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.learnWithNoLimitsTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.startButtonLockIcon;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R.id.startButtonText;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.timerTextView;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    i = R.id.unlockButton;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        return new JourneyLockedItemHintBinding((ConstraintLayout) view, textView, bottomSheetDragHandleView, imageView, textView2, imageView2, textView3, textView4, linearLayout);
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
