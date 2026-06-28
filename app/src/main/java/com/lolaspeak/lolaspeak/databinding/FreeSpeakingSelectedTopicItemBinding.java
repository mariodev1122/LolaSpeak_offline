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
public final class FreeSpeakingSelectedTopicItemBinding implements ViewBinding {
    public final ImageView freeSpeakingCategoryImage;
    public final TextView freeSpeakingCategoryName;
    public final DashedCircularProgressView freeSpeakingGoalsProgress;
    public final ImageView freeSpeakingGoalsStar;
    public final TextView freeSpeakingTopicDescription;
    public final ImageView freeSpeakingTopicImage;
    public final View lockIcon;
    private final ConstraintLayout rootView;

    private FreeSpeakingSelectedTopicItemBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, DashedCircularProgressView dashedCircularProgressView, ImageView imageView2, TextView textView2, ImageView imageView3, View view) {
        this.rootView = constraintLayout;
        this.freeSpeakingCategoryImage = imageView;
        this.freeSpeakingCategoryName = textView;
        this.freeSpeakingGoalsProgress = dashedCircularProgressView;
        this.freeSpeakingGoalsStar = imageView2;
        this.freeSpeakingTopicDescription = textView2;
        this.freeSpeakingTopicImage = imageView3;
        this.lockIcon = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FreeSpeakingSelectedTopicItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FreeSpeakingSelectedTopicItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.free_speaking_selected_topic_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FreeSpeakingSelectedTopicItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.freeSpeakingCategoryImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.freeSpeakingCategoryName;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.freeSpeakingGoalsProgress;
                DashedCircularProgressView dashedCircularProgressView = (DashedCircularProgressView) ViewBindings.findChildViewById(view, i);
                if (dashedCircularProgressView != null) {
                    i = R.id.freeSpeakingGoalsStar;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.freeSpeakingTopicDescription;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.freeSpeakingTopicImage;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.lockIcon))) != null) {
                                return new FreeSpeakingSelectedTopicItemBinding((ConstraintLayout) view, imageView, textView, dashedCircularProgressView, imageView2, textView2, imageView3, findChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
