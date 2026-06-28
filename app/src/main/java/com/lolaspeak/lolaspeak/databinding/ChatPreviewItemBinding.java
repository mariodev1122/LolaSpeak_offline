package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ChatPreviewItemBinding implements ViewBinding {
    public final ImageView chatPreviewLogo;
    public final CardView chatPreviewLogoContainer;
    public final TextView chatPreviewProgress;
    public final ConstraintLayout chatPreviewProgressContainer;
    public final TextView chatPreviewTitle;
    public final TextureView chatPreviewVideoTexture;
    public final View completedTick;
    public final View itemLock;
    private final ConstraintLayout rootView;

    private ChatPreviewItemBinding(ConstraintLayout constraintLayout, ImageView imageView, CardView cardView, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, TextureView textureView, View view, View view2) {
        this.rootView = constraintLayout;
        this.chatPreviewLogo = imageView;
        this.chatPreviewLogoContainer = cardView;
        this.chatPreviewProgress = textView;
        this.chatPreviewProgressContainer = constraintLayout2;
        this.chatPreviewTitle = textView2;
        this.chatPreviewVideoTexture = textureView;
        this.completedTick = view;
        this.itemLock = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ChatPreviewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatPreviewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_preview_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatPreviewItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.chatPreviewLogo;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.chatPreviewLogoContainer;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.chatPreviewProgress;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.chatPreviewProgressContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.chatPreviewTitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.chatPreviewVideoTexture;
                            TextureView textureView = (TextureView) ViewBindings.findChildViewById(view, i);
                            if (textureView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.completedTick))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.itemLock))) != null) {
                                return new ChatPreviewItemBinding((ConstraintLayout) view, imageView, cardView, textView, constraintLayout, textView2, textureView, findChildViewById, findChildViewById2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
