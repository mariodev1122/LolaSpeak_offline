package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class EpisodeProgressIconsViewBinding implements ViewBinding {
    public final ImageView action;
    public final LinearLayout actionContainer;
    public final View actionIndicator;
    public final ImageView pronunciation;
    public final LinearLayout pronunciationContainer;
    public final View pronunciationIndicator;
    private final ConstraintLayout rootView;
    public final ImageView tips;
    public final LinearLayout tipsContainer;
    public final View tipsIndicator;
    public final ImageView training;
    public final LinearLayout trainingContainer;
    public final View trainingIndicator;

    private EpisodeProgressIconsViewBinding(ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, View view, ImageView imageView2, LinearLayout linearLayout2, View view2, ImageView imageView3, LinearLayout linearLayout3, View view3, ImageView imageView4, LinearLayout linearLayout4, View view4) {
        this.rootView = constraintLayout;
        this.action = imageView;
        this.actionContainer = linearLayout;
        this.actionIndicator = view;
        this.pronunciation = imageView2;
        this.pronunciationContainer = linearLayout2;
        this.pronunciationIndicator = view2;
        this.tips = imageView3;
        this.tipsContainer = linearLayout3;
        this.tipsIndicator = view3;
        this.training = imageView4;
        this.trainingContainer = linearLayout4;
        this.trainingIndicator = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EpisodeProgressIconsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EpisodeProgressIconsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.episode_progress_icons_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EpisodeProgressIconsViewBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.action;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.actionContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.actionIndicator))) != null) {
                i = R.id.pronunciation;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.pronunciationContainer;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.pronunciationIndicator))) != null) {
                        i = R.id.tips;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView3 != null) {
                            i = R.id.tipsContainer;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout3 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.tipsIndicator))) != null) {
                                i = R.id.training;
                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView4 != null) {
                                    i = R.id.trainingContainer;
                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout4 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.trainingIndicator))) != null) {
                                        return new EpisodeProgressIconsViewBinding((ConstraintLayout) view, imageView, linearLayout, findChildViewById, imageView2, linearLayout2, findChildViewById2, imageView3, linearLayout3, findChildViewById3, imageView4, linearLayout4, findChildViewById4);
                                    }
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
