package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent;

/* loaded from: classes3.dex */
public final class ActivityLeaderboardBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final Button continueButton;
    public final LeaderboardComponent leaderboardComponent;
    public final FrameLayout loader;
    private final ConstraintLayout rootView;

    private ActivityLeaderboardBinding(ConstraintLayout constraintLayout, ImageButton imageButton, Button button, LeaderboardComponent leaderboardComponent, FrameLayout frameLayout) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.leaderboardComponent = leaderboardComponent;
        this.loader = frameLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityLeaderboardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLeaderboardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_leaderboard, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityLeaderboardBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.continueButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.leaderboardComponent;
                LeaderboardComponent leaderboardComponent = (LeaderboardComponent) ViewBindings.findChildViewById(view, i);
                if (leaderboardComponent != null) {
                    i = R.id.loader;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        return new ActivityLeaderboardBinding((ConstraintLayout) view, imageButton, button, leaderboardComponent, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
