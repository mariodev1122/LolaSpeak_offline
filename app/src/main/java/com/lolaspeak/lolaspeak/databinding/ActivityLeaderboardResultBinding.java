package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityLeaderboardResultBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final FrameLayout contentContainer;
    public final Button continueButton;
    public final EdgeToEdgeConstraintLayout rootView;
    private final EdgeToEdgeConstraintLayout rootView_;

    private ActivityLeaderboardResultBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, FrameLayout frameLayout, Button button, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout2) {
        this.rootView_ = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.contentContainer = frameLayout;
        this.continueButton = button;
        this.rootView = edgeToEdgeConstraintLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView_;
    }

    public static ActivityLeaderboardResultBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLeaderboardResultBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_leaderboard_result, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityLeaderboardResultBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.contentContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.continueButton;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) view;
                    return new ActivityLeaderboardResultBinding(edgeToEdgeConstraintLayout, imageButton, frameLayout, button, edgeToEdgeConstraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
