package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.RewardProgress;

/* loaded from: classes3.dex */
public final class ActivityWordsRewardBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final Button continueButton;
    public final ConstraintLayout inProgressWordsContainer;
    public final RecyclerView inProgressWordsRecyclerView;
    public final TextView inProgressWordsTextView;
    public final ConstraintLayout learnedWordsContainer;
    public final RecyclerView learnedWordsRecyclerView;
    public final TextView learnedWordsTextView;
    public final RewardProgress progressBar;
    private final EdgeToEdgeConstraintLayout rootView;
    public final Space spaceUnderProgress;
    public final TextView titleLabel;

    private ActivityWordsRewardBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, Button button, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, ConstraintLayout constraintLayout2, RecyclerView recyclerView2, TextView textView2, RewardProgress rewardProgress, Space space, TextView textView3) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.inProgressWordsContainer = constraintLayout;
        this.inProgressWordsRecyclerView = recyclerView;
        this.inProgressWordsTextView = textView;
        this.learnedWordsContainer = constraintLayout2;
        this.learnedWordsRecyclerView = recyclerView2;
        this.learnedWordsTextView = textView2;
        this.progressBar = rewardProgress;
        this.spaceUnderProgress = space;
        this.titleLabel = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityWordsRewardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWordsRewardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_words_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityWordsRewardBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.continueButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.inProgressWordsContainer;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.inProgressWordsRecyclerView;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.inProgressWordsTextView;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.learnedWordsContainer;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout2 != null) {
                                i = R.id.learnedWordsRecyclerView;
                                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                if (recyclerView2 != null) {
                                    i = R.id.learnedWordsTextView;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.progressBar;
                                        RewardProgress rewardProgress = (RewardProgress) ViewBindings.findChildViewById(view, i);
                                        if (rewardProgress != null) {
                                            i = R.id.spaceUnderProgress;
                                            Space space = (Space) ViewBindings.findChildViewById(view, i);
                                            if (space != null) {
                                                i = R.id.titleLabel;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    return new ActivityWordsRewardBinding((EdgeToEdgeConstraintLayout) view, imageButton, button, constraintLayout, recyclerView, textView, constraintLayout2, recyclerView2, textView2, rewardProgress, space, textView3);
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
