package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ChatDifficultySelectorBinding implements ViewBinding {
    public final LinearLayout difficultyAdvancedButton;
    public final ImageView difficultyAdvancedTick;
    public final LinearLayout difficultyBeginnerButton;
    public final ImageView difficultyBeginnerTick;
    public final LinearLayout difficultyGuidedButton;
    public final ImageView difficultyGuidedTick;
    public final LinearLayout difficultyIntermediateButton;
    public final ImageView difficultyIntermediateTick;
    public final BottomSheetDragHandleView dragHandle;
    private final ConstraintLayout rootView;

    private ChatDifficultySelectorBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, ImageView imageView2, LinearLayout linearLayout3, ImageView imageView3, LinearLayout linearLayout4, ImageView imageView4, BottomSheetDragHandleView bottomSheetDragHandleView) {
        this.rootView = constraintLayout;
        this.difficultyAdvancedButton = linearLayout;
        this.difficultyAdvancedTick = imageView;
        this.difficultyBeginnerButton = linearLayout2;
        this.difficultyBeginnerTick = imageView2;
        this.difficultyGuidedButton = linearLayout3;
        this.difficultyGuidedTick = imageView3;
        this.difficultyIntermediateButton = linearLayout4;
        this.difficultyIntermediateTick = imageView4;
        this.dragHandle = bottomSheetDragHandleView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ChatDifficultySelectorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatDifficultySelectorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_difficulty_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatDifficultySelectorBinding bind(View view) {
        int i = R.id.difficultyAdvancedButton;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.difficultyAdvancedTick;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.difficultyBeginnerButton;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.difficultyBeginnerTick;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.difficultyGuidedButton;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout3 != null) {
                            i = R.id.difficultyGuidedTick;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null) {
                                i = R.id.difficultyIntermediateButton;
                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout4 != null) {
                                    i = R.id.difficultyIntermediateTick;
                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView4 != null) {
                                        i = R.id.dragHandle;
                                        BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) ViewBindings.findChildViewById(view, i);
                                        if (bottomSheetDragHandleView != null) {
                                            return new ChatDifficultySelectorBinding((ConstraintLayout) view, linearLayout, imageView, linearLayout2, imageView2, linearLayout3, imageView3, linearLayout4, imageView4, bottomSheetDragHandleView);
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
