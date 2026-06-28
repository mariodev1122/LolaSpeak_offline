package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;

/* loaded from: classes3.dex */
public final class FreeSpeakingCategoryTopicItemBinding implements ViewBinding {
    public final View lockIcon;
    private final ConstraintLayout rootView;
    public final TextView topicDescription;
    public final DashedCircularProgressView topicGoalsProgress;
    public final ImageView topicGoalsStar;
    public final ShapeableImageView topicImage;

    private FreeSpeakingCategoryTopicItemBinding(ConstraintLayout constraintLayout, View view, TextView textView, DashedCircularProgressView dashedCircularProgressView, ImageView imageView, ShapeableImageView shapeableImageView) {
        this.rootView = constraintLayout;
        this.lockIcon = view;
        this.topicDescription = textView;
        this.topicGoalsProgress = dashedCircularProgressView;
        this.topicGoalsStar = imageView;
        this.topicImage = shapeableImageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FreeSpeakingCategoryTopicItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FreeSpeakingCategoryTopicItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.free_speaking_category_topic_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FreeSpeakingCategoryTopicItemBinding bind(View view) {
        int i = R.id.lockIcon;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.topicDescription;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.topicGoalsProgress;
                DashedCircularProgressView dashedCircularProgressView = (DashedCircularProgressView) ViewBindings.findChildViewById(view, i);
                if (dashedCircularProgressView != null) {
                    i = R.id.topicGoalsStar;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.topicImage;
                        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                        if (shapeableImageView != null) {
                            return new FreeSpeakingCategoryTopicItemBinding((ConstraintLayout) view, findChildViewById, textView, dashedCircularProgressView, imageView, shapeableImageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
