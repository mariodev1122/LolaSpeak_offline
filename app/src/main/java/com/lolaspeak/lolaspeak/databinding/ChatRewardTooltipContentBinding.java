package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ChatRewardTooltipContentBinding implements ViewBinding {
    private final TextView rootView;

    private ChatRewardTooltipContentBinding(TextView textView) {
        this.rootView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TextView getRoot() {
        return this.rootView;
    }

    public static ChatRewardTooltipContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatRewardTooltipContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_reward_tooltip_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatRewardTooltipContentBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new ChatRewardTooltipContentBinding((TextView) view);
    }
}
