package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;

/* loaded from: classes3.dex */
public final class FreeSpeakingProgramTopicItemBinding implements ViewBinding {
    public final View arrowIcon;
    public final View clickableArea;
    public final View lockIcon;
    private final ConstraintLayout rootView;
    public final TextView topicDescription;
    public final DashedCircularProgressView topicGoalsProgress;
    public final View topicGoalsStar;
    public final ShapeableImageView topicImage;

    private FreeSpeakingProgramTopicItemBinding(ConstraintLayout constraintLayout, View view, View view2, View view3, TextView textView, DashedCircularProgressView dashedCircularProgressView, View view4, ShapeableImageView shapeableImageView) {
        this.rootView = constraintLayout;
        this.arrowIcon = view;
        this.clickableArea = view2;
        this.lockIcon = view3;
        this.topicDescription = textView;
        this.topicGoalsProgress = dashedCircularProgressView;
        this.topicGoalsStar = view4;
        this.topicImage = shapeableImageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FreeSpeakingProgramTopicItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FreeSpeakingProgramTopicItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.free_speaking_program_topic_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FreeSpeakingProgramTopicItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.arrowIcon;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.clickableArea))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.lockIcon))) != null) {
            i = R.id.topicDescription;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.topicGoalsProgress;
                DashedCircularProgressView dashedCircularProgressView = (DashedCircularProgressView) ViewBindings.findChildViewById(view, i);
                if (dashedCircularProgressView != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.topicGoalsStar))) != null) {
                    i = R.id.topicImage;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                    if (shapeableImageView != null) {
                        return new FreeSpeakingProgramTopicItemBinding((ConstraintLayout) view, findChildViewById4, findChildViewById, findChildViewById2, textView, dashedCircularProgressView, findChildViewById3, shapeableImageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
