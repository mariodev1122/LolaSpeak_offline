package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class FragmentFeedbackBinding implements ViewBinding {
    public final BottomSheetDragHandleView dragHandle;
    public final EditText emailInput;
    public final TextView emailTextView;
    public final ConstraintLayout emailUIContainer;
    public final ImageView faceIcon;
    public final EditText messageInput;
    public final ConstraintLayout reactionContainer;
    public final ConstraintLayout reactionMeh;
    public final FrameLayout reactionMehBackground;
    public final TextView reactionMehText;
    public final ConstraintLayout reactionOkay;
    public final FrameLayout reactionOkayBackground;
    public final TextView reactionOkayText;
    public final ConstraintLayout reactionSuper;
    public final FrameLayout reactionSuperBackground;
    public final TextView reactionSuperText;
    private final ConstraintLayout rootView;
    public final Button sendButton;
    public final TextView skipTextView;
    public final TextView titleTextView;
    public final ConstraintLayout uiContainer;
    public final ImageView warningIcon;

    private FragmentFeedbackBinding(ConstraintLayout constraintLayout, BottomSheetDragHandleView bottomSheetDragHandleView, EditText editText, TextView textView, ConstraintLayout constraintLayout2, ImageView imageView, EditText editText2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, FrameLayout frameLayout, TextView textView2, ConstraintLayout constraintLayout5, FrameLayout frameLayout2, TextView textView3, ConstraintLayout constraintLayout6, FrameLayout frameLayout3, TextView textView4, Button button, TextView textView5, TextView textView6, ConstraintLayout constraintLayout7, ImageView imageView2) {
        this.rootView = constraintLayout;
        this.dragHandle = bottomSheetDragHandleView;
        this.emailInput = editText;
        this.emailTextView = textView;
        this.emailUIContainer = constraintLayout2;
        this.faceIcon = imageView;
        this.messageInput = editText2;
        this.reactionContainer = constraintLayout3;
        this.reactionMeh = constraintLayout4;
        this.reactionMehBackground = frameLayout;
        this.reactionMehText = textView2;
        this.reactionOkay = constraintLayout5;
        this.reactionOkayBackground = frameLayout2;
        this.reactionOkayText = textView3;
        this.reactionSuper = constraintLayout6;
        this.reactionSuperBackground = frameLayout3;
        this.reactionSuperText = textView4;
        this.sendButton = button;
        this.skipTextView = textView5;
        this.titleTextView = textView6;
        this.uiContainer = constraintLayout7;
        this.warningIcon = imageView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentFeedbackBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFeedbackBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_feedback, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentFeedbackBinding bind(View view) {
        int i = R.id.dragHandle;
        BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) ViewBindings.findChildViewById(view, i);
        if (bottomSheetDragHandleView != null) {
            i = R.id.emailInput;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
            if (editText != null) {
                i = R.id.emailTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.emailUIContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.faceIcon;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.messageInput;
                            EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                            if (editText2 != null) {
                                i = R.id.reactionContainer;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout2 != null) {
                                    i = R.id.reactionMeh;
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (constraintLayout3 != null) {
                                        i = R.id.reactionMehBackground;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout != null) {
                                            i = R.id.reactionMehText;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.reactionOkay;
                                                ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                if (constraintLayout4 != null) {
                                                    i = R.id.reactionOkayBackground;
                                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                    if (frameLayout2 != null) {
                                                        i = R.id.reactionOkayText;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            i = R.id.reactionSuper;
                                                            ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                            if (constraintLayout5 != null) {
                                                                i = R.id.reactionSuperBackground;
                                                                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                if (frameLayout3 != null) {
                                                                    i = R.id.reactionSuperText;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.sendButton;
                                                                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                                                                        if (button != null) {
                                                                            i = R.id.skipTextView;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.titleTextView;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.uiContainer;
                                                                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                    if (constraintLayout6 != null) {
                                                                                        i = R.id.warningIcon;
                                                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                        if (imageView2 != null) {
                                                                                            return new FragmentFeedbackBinding((ConstraintLayout) view, bottomSheetDragHandleView, editText, textView, constraintLayout, imageView, editText2, constraintLayout2, constraintLayout3, frameLayout, textView2, constraintLayout4, frameLayout2, textView3, constraintLayout5, frameLayout3, textView4, button, textView5, textView6, constraintLayout6, imageView2);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
