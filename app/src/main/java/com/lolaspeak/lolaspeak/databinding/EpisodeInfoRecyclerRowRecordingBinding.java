package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class EpisodeInfoRecyclerRowRecordingBinding implements ViewBinding {
    private final ConstraintLayout rootView;

    private EpisodeInfoRecyclerRowRecordingBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EpisodeInfoRecyclerRowRecordingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EpisodeInfoRecyclerRowRecordingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.episode_info_recycler_row_recording, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EpisodeInfoRecyclerRowRecordingBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EpisodeInfoRecyclerRowRecordingBinding((ConstraintLayout) view);
    }
}
