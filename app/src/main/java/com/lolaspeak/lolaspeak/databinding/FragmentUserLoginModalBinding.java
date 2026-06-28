package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class FragmentUserLoginModalBinding implements ViewBinding {
    public final Button actionButton;
    public final ImageView challengeIcon;
    public final TextView challengeMessage;
    public final BottomSheetDragHandleView dragHandle;
    public final TextView lolaspeakMessage;
    public final ProgressBar progressButton;
    private final ConstraintLayout rootView;
    public final EditText textEdit;

    private FragmentUserLoginModalBinding(ConstraintLayout constraintLayout, Button button, ImageView imageView, TextView textView, BottomSheetDragHandleView bottomSheetDragHandleView, TextView textView2, ProgressBar progressBar, EditText editText) {
        this.rootView = constraintLayout;
        this.actionButton = button;
        this.challengeIcon = imageView;
        this.challengeMessage = textView;
        this.dragHandle = bottomSheetDragHandleView;
        this.lolaspeakMessage = textView2;
        this.progressButton = progressBar;
        this.textEdit = editText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentUserLoginModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentUserLoginModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_user_login_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentUserLoginModalBinding bind(View view) {
        int i = R.id.actionButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.challengeIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.challengeMessage;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.dragHandle;
                    BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) ViewBindings.findChildViewById(view, i);
                    if (bottomSheetDragHandleView != null) {
                        i = R.id.lolaspeakMessage;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.progressButton;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                            if (progressBar != null) {
                                i = R.id.textEdit;
                                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                if (editText != null) {
                                    return new FragmentUserLoginModalBinding((ConstraintLayout) view, button, imageView, textView, bottomSheetDragHandleView, textView2, progressBar, editText);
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
