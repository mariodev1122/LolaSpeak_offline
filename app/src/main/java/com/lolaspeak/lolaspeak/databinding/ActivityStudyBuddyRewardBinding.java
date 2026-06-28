package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.RewardProgress;

/* loaded from: classes3.dex */
public final class ActivityStudyBuddyRewardBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final ImageButton issueButton;
    public final EdgeToEdgeConstraintLayout nestedContainer;
    public final Button nextPracticeButton;
    public final RewardProgress progressBar;
    public final RecyclerView recyclerView;
    private final EdgeToEdgeConstraintLayout rootView;
    public final NestedScrollView scrollContainer;
    public final TextView titleLabel;
    public final LinearLayout tryAgainButton;

    private ActivityStudyBuddyRewardBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, ImageButton imageButton2, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout2, Button button, RewardProgress rewardProgress, RecyclerView recyclerView, NestedScrollView nestedScrollView, TextView textView, LinearLayout linearLayout) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.issueButton = imageButton2;
        this.nestedContainer = edgeToEdgeConstraintLayout2;
        this.nextPracticeButton = button;
        this.progressBar = rewardProgress;
        this.recyclerView = recyclerView;
        this.scrollContainer = nestedScrollView;
        this.titleLabel = textView;
        this.tryAgainButton = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityStudyBuddyRewardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityStudyBuddyRewardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_study_buddy_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityStudyBuddyRewardBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.issueButton;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton2 != null) {
                i = R.id.nestedContainer;
                EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (edgeToEdgeConstraintLayout != null) {
                    i = R.id.nextPracticeButton;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.progressBar;
                        RewardProgress rewardProgress = (RewardProgress) ViewBindings.findChildViewById(view, i);
                        if (rewardProgress != null) {
                            i = R.id.recyclerView;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R.id.scrollContainer;
                                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                if (nestedScrollView != null) {
                                    i = R.id.titleLabel;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        i = R.id.tryAgainButton;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            return new ActivityStudyBuddyRewardBinding((EdgeToEdgeConstraintLayout) view, imageButton, imageButton2, edgeToEdgeConstraintLayout, button, rewardProgress, recyclerView, nestedScrollView, textView, linearLayout);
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
