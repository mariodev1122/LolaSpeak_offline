package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ChatMessageTextItemBinding implements ViewBinding {
    public final ImageButton favoritesButton;
    public final ShapeableImageView messageImage;
    public final FrameLayout messageImageContainer;
    public final TextView messageTextView;
    private final ConstraintLayout rootView;
    public final ConstraintLayout textMessageContainer;
    public final ImageButton translateButton;
    public final TextView translationTextView;

    private ChatMessageTextItemBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ShapeableImageView shapeableImageView, FrameLayout frameLayout, TextView textView, ConstraintLayout constraintLayout2, ImageButton imageButton2, TextView textView2) {
        this.rootView = constraintLayout;
        this.favoritesButton = imageButton;
        this.messageImage = shapeableImageView;
        this.messageImageContainer = frameLayout;
        this.messageTextView = textView;
        this.textMessageContainer = constraintLayout2;
        this.translateButton = imageButton2;
        this.translationTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ChatMessageTextItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatMessageTextItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_message_text_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatMessageTextItemBinding bind(View view) {
        int i = R.id.favoritesButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.messageImage;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
            if (shapeableImageView != null) {
                i = R.id.messageImageContainer;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.messageTextView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.textMessageContainer;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout != null) {
                            i = R.id.translateButton;
                            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton2 != null) {
                                i = R.id.translationTextView;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    return new ChatMessageTextItemBinding((ConstraintLayout) view, imageButton, shapeableImageView, frameLayout, textView, constraintLayout, imageButton2, textView2);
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
