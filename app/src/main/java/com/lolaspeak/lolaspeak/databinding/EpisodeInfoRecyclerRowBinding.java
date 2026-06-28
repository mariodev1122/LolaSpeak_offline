package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class EpisodeInfoRecyclerRowBinding implements ViewBinding {
    public final ImageView arrowIcon;
    public final ImageView backgroundImage;
    public final View bottomLine;
    public final ImageView chevron;
    public final ConstraintLayout container;
    public final TextView descriptionActive;
    public final TextView descriptionCompleted;
    public final ConstraintLayout episodeInfoRow;
    public final LinearLayout expandedInfo;
    public final ImageView icon;
    public final LinearLayout infoTop;
    public final ProgressBar progress;
    public final FrameLayout progressContainer;
    public final TextView progressPercent;
    public final TextView progressPercentPreview;
    private final ConstraintLayout rootView;
    public final ImageView status;
    public final TextView titleLabel;
    public final View topLine;

    private EpisodeInfoRecyclerRowBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, View view, ImageView imageView3, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, ConstraintLayout constraintLayout3, LinearLayout linearLayout, ImageView imageView4, LinearLayout linearLayout2, ProgressBar progressBar, FrameLayout frameLayout, TextView textView3, TextView textView4, ImageView imageView5, TextView textView5, View view2) {
        this.rootView = constraintLayout;
        this.arrowIcon = imageView;
        this.backgroundImage = imageView2;
        this.bottomLine = view;
        this.chevron = imageView3;
        this.container = constraintLayout2;
        this.descriptionActive = textView;
        this.descriptionCompleted = textView2;
        this.episodeInfoRow = constraintLayout3;
        this.expandedInfo = linearLayout;
        this.icon = imageView4;
        this.infoTop = linearLayout2;
        this.progress = progressBar;
        this.progressContainer = frameLayout;
        this.progressPercent = textView3;
        this.progressPercentPreview = textView4;
        this.status = imageView5;
        this.titleLabel = textView5;
        this.topLine = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EpisodeInfoRecyclerRowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EpisodeInfoRecyclerRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.episode_info_recycler_row, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EpisodeInfoRecyclerRowBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.arrowIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.backgroundImage;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.bottomLine))) != null) {
                i = R.id.chevron;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R.id.container;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.descriptionActive;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.descriptionCompleted;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                                i = R.id.expandedInfo;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.icon;
                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView4 != null) {
                                        i = R.id.infoTop;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.progress;
                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                            if (progressBar != null) {
                                                i = R.id.progressContainer;
                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                if (frameLayout != null) {
                                                    i = R.id.progressPercent;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView3 != null) {
                                                        i = R.id.progressPercentPreview;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView4 != null) {
                                                            i = R.id.status;
                                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView5 != null) {
                                                                i = R.id.titleLabel;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView5 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.topLine))) != null) {
                                                                    return new EpisodeInfoRecyclerRowBinding(constraintLayout2, imageView, imageView2, findChildViewById, imageView3, constraintLayout, textView, textView2, constraintLayout2, linearLayout, imageView4, linearLayout2, progressBar, frameLayout, textView3, textView4, imageView5, textView5, findChildViewById2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
