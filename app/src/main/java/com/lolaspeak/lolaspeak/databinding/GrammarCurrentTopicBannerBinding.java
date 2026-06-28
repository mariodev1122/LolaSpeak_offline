package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;

/* loaded from: classes3.dex */
public final class GrammarCurrentTopicBannerBinding implements ViewBinding {
    public final TextView currentTopicDescription;
    public final View lockIcon;
    private final ConstraintLayout rootView;
    public final DashedCircularProgressView topicProgress;
    public final ImageView topicTick;

    private GrammarCurrentTopicBannerBinding(ConstraintLayout constraintLayout, TextView textView, View view, DashedCircularProgressView dashedCircularProgressView, ImageView imageView) {
        this.rootView = constraintLayout;
        this.currentTopicDescription = textView;
        this.lockIcon = view;
        this.topicProgress = dashedCircularProgressView;
        this.topicTick = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static GrammarCurrentTopicBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GrammarCurrentTopicBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.grammar_current_topic_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GrammarCurrentTopicBannerBinding bind(View view) {
        View findChildViewById;
        int i = R.id.currentTopicDescription;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.lockIcon))) != null) {
            i = R.id.topicProgress;
            DashedCircularProgressView dashedCircularProgressView = (DashedCircularProgressView) ViewBindings.findChildViewById(view, i);
            if (dashedCircularProgressView != null) {
                i = R.id.topicTick;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    return new GrammarCurrentTopicBannerBinding((ConstraintLayout) view, textView, findChildViewById, dashedCircularProgressView, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
