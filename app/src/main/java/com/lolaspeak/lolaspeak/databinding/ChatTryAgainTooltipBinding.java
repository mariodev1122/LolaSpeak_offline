package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AdaptiveTextView;

/* loaded from: classes3.dex */
public final class ChatTryAgainTooltipBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final AdaptiveTextView tooltipTextView;

    private ChatTryAgainTooltipBinding(LinearLayout linearLayout, AdaptiveTextView adaptiveTextView) {
        this.rootView = linearLayout;
        this.tooltipTextView = adaptiveTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ChatTryAgainTooltipBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatTryAgainTooltipBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_try_again_tooltip, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatTryAgainTooltipBinding bind(View view) {
        int i = R.id.tooltipTextView;
        AdaptiveTextView adaptiveTextView = (AdaptiveTextView) ViewBindings.findChildViewById(view, i);
        if (adaptiveTextView != null) {
            return new ChatTryAgainTooltipBinding((LinearLayout) view, adaptiveTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
