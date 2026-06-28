package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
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
public final class ReadingChatSpeakListItemBinding implements ViewBinding {
    public final View backgroundView;
    public final View completedIcon;
    public final View lockedIcon;
    public final CardView logoContainer;
    public final ImageView logoView;
    public final TextView partnerNameView;
    private final ConstraintLayout rootView;
    public final TextView topicTitleView;

    private ReadingChatSpeakListItemBinding(ConstraintLayout constraintLayout, View view, View view2, View view3, CardView cardView, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.backgroundView = view;
        this.completedIcon = view2;
        this.lockedIcon = view3;
        this.logoContainer = cardView;
        this.logoView = imageView;
        this.partnerNameView = textView;
        this.topicTitleView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ReadingChatSpeakListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReadingChatSpeakListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.reading_chat_speak_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ReadingChatSpeakListItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.backgroundView;
        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.completedIcon))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.lockedIcon))) != null) {
            i = R.id.logoContainer;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.logoView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.partnerNameView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.topicTitleView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new ReadingChatSpeakListItemBinding((ConstraintLayout) view, findChildViewById3, findChildViewById, findChildViewById2, cardView, imageView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
