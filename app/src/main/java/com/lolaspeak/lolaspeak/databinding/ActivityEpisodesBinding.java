package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.OscarModalComponent;

/* loaded from: classes3.dex */
public final class ActivityEpisodesBinding implements ViewBinding {
    public final ImageButton backButton;
    public final RecyclerView episodeRecycleView;
    public final LinearLayout loader;
    public final OscarModalComponent oscarModal;
    private final FrameLayout rootView;

    private ActivityEpisodesBinding(FrameLayout frameLayout, ImageButton imageButton, RecyclerView recyclerView, LinearLayout linearLayout, OscarModalComponent oscarModalComponent) {
        this.rootView = frameLayout;
        this.backButton = imageButton;
        this.episodeRecycleView = recyclerView;
        this.loader = linearLayout;
        this.oscarModal = oscarModalComponent;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityEpisodesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityEpisodesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_episodes, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityEpisodesBinding bind(View view) {
        int i = R.id.backButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.episodeRecycleView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.loader;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.oscarModal;
                    OscarModalComponent oscarModalComponent = (OscarModalComponent) ViewBindings.findChildViewById(view, i);
                    if (oscarModalComponent != null) {
                        return new ActivityEpisodesBinding((FrameLayout) view, imageButton, recyclerView, linearLayout, oscarModalComponent);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
