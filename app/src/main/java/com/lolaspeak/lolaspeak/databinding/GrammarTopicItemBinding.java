package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;

/* loaded from: classes3.dex */
public final class GrammarTopicItemBinding implements ViewBinding {
    public final RecyclerView exercisesRecyclerView;
    public final View lockIcon;
    private final ConstraintLayout rootView;
    public final ConstraintLayout titleContainer;
    public final TextView topicDescriptionCollapsed;
    public final TextView topicDescriptionExpanded;
    public final DashedCircularProgressView topicProgress;
    public final ImageView topicTick;

    private GrammarTopicItemBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, View view, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, DashedCircularProgressView dashedCircularProgressView, ImageView imageView) {
        this.rootView = constraintLayout;
        this.exercisesRecyclerView = recyclerView;
        this.lockIcon = view;
        this.titleContainer = constraintLayout2;
        this.topicDescriptionCollapsed = textView;
        this.topicDescriptionExpanded = textView2;
        this.topicProgress = dashedCircularProgressView;
        this.topicTick = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static GrammarTopicItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GrammarTopicItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.grammar_topic_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GrammarTopicItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.exercisesRecyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.lockIcon))) != null) {
            i = R.id.titleContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.topicDescriptionCollapsed;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.topicDescriptionExpanded;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.topicProgress;
                        DashedCircularProgressView dashedCircularProgressView = (DashedCircularProgressView) ViewBindings.findChildViewById(view, i);
                        if (dashedCircularProgressView != null) {
                            i = R.id.topicTick;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                return new GrammarTopicItemBinding((ConstraintLayout) view, recyclerView, findChildViewById, constraintLayout, textView, textView2, dashedCircularProgressView, imageView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
