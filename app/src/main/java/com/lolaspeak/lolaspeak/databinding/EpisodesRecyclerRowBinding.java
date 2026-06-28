package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.episodes.component.EpisodeProgressIconsView;

/* loaded from: classes3.dex */
public final class EpisodesRecyclerRowBinding implements ViewBinding {
    public final View bottomNumericLine;
    public final TextView episodeDuration;
    public final ImageView episodePoster;
    public final EpisodeProgressIconsView episodeProgressIconsView;
    public final View episodeRowBackground;
    public final TextView episodeTitle;
    public final FrameLayout nextButton;
    public final TextView numericLabel;
    public final CardView posterContainer;
    private final ConstraintLayout rootView;
    public final View topNumericLine;

    private EpisodesRecyclerRowBinding(ConstraintLayout constraintLayout, View view, TextView textView, ImageView imageView, EpisodeProgressIconsView episodeProgressIconsView, View view2, TextView textView2, FrameLayout frameLayout, TextView textView3, CardView cardView, View view3) {
        this.rootView = constraintLayout;
        this.bottomNumericLine = view;
        this.episodeDuration = textView;
        this.episodePoster = imageView;
        this.episodeProgressIconsView = episodeProgressIconsView;
        this.episodeRowBackground = view2;
        this.episodeTitle = textView2;
        this.nextButton = frameLayout;
        this.numericLabel = textView3;
        this.posterContainer = cardView;
        this.topNumericLine = view3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EpisodesRecyclerRowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EpisodesRecyclerRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.episodes_recycler_row, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EpisodesRecyclerRowBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.bottomNumericLine;
        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById3 != null) {
            i = R.id.episodeDuration;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.episodePoster;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.episodeProgressIconsView;
                    EpisodeProgressIconsView episodeProgressIconsView = (EpisodeProgressIconsView) ViewBindings.findChildViewById(view, i);
                    if (episodeProgressIconsView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.episodeRowBackground))) != null) {
                        i = R.id.episodeTitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.nextButton;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.numericLabel;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.posterContainer;
                                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                    if (cardView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.topNumericLine))) != null) {
                                        return new EpisodesRecyclerRowBinding((ConstraintLayout) view, findChildViewById3, textView, imageView, episodeProgressIconsView, findChildViewById, textView2, frameLayout, textView3, cardView, findChildViewById2);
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
