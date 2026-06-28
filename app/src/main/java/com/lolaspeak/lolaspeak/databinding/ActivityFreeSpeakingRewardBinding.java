package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.components.ImageViewProgressComponent;
import com.lolaspeak.lolaspeak.modules.profile.components.ProfilePalmComponent;

/* loaded from: classes3.dex */
public final class ActivityFreeSpeakingRewardBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final NestedScrollView contentScrollView;
    public final Button continueButton;
    public final EdgeToEdgeConstraintLayout continueView;
    public final TextView goalsCompletedTextView;
    public final GradientProgress grammarProgress;
    public final TextView grammarTextView;
    public final TextView levelTextView;
    public final GradientProgress nativenessProgress;
    public final TextView nativenessTextView;
    private final ConstraintLayout rootView;
    public final LinearLayout scoreContainer;
    public final Button startOverButton;
    public final ImageViewProgressComponent tasksProgressComponent;
    public final TextView titleLabel;
    public final ProfilePalmComponent wordsSpoken;

    private ActivityFreeSpeakingRewardBinding(ConstraintLayout constraintLayout, ImageButton imageButton, NestedScrollView nestedScrollView, Button button, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, TextView textView, GradientProgress gradientProgress, TextView textView2, TextView textView3, GradientProgress gradientProgress2, TextView textView4, LinearLayout linearLayout, Button button2, ImageViewProgressComponent imageViewProgressComponent, TextView textView5, ProfilePalmComponent profilePalmComponent) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.contentScrollView = nestedScrollView;
        this.continueButton = button;
        this.continueView = edgeToEdgeConstraintLayout;
        this.goalsCompletedTextView = textView;
        this.grammarProgress = gradientProgress;
        this.grammarTextView = textView2;
        this.levelTextView = textView3;
        this.nativenessProgress = gradientProgress2;
        this.nativenessTextView = textView4;
        this.scoreContainer = linearLayout;
        this.startOverButton = button2;
        this.tasksProgressComponent = imageViewProgressComponent;
        this.titleLabel = textView5;
        this.wordsSpoken = profilePalmComponent;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFreeSpeakingRewardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityFreeSpeakingRewardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_free_speaking_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityFreeSpeakingRewardBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.contentScrollView;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
            if (nestedScrollView != null) {
                i = R.id.continueButton;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    i = R.id.continueView;
                    EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (edgeToEdgeConstraintLayout != null) {
                        i = R.id.goalsCompletedTextView;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.grammarProgress;
                            GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                            if (gradientProgress != null) {
                                i = R.id.grammarTextView;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.levelTextView;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.nativenessProgress;
                                        GradientProgress gradientProgress2 = (GradientProgress) ViewBindings.findChildViewById(view, i);
                                        if (gradientProgress2 != null) {
                                            i = R.id.nativenessTextView;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.scoreContainer;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout != null) {
                                                    i = R.id.startOverButton;
                                                    Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                                    if (button2 != null) {
                                                        i = R.id.tasksProgressComponent;
                                                        ImageViewProgressComponent imageViewProgressComponent = (ImageViewProgressComponent) ViewBindings.findChildViewById(view, i);
                                                        if (imageViewProgressComponent != null) {
                                                            i = R.id.titleLabel;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView5 != null) {
                                                                i = R.id.wordsSpoken;
                                                                ProfilePalmComponent profilePalmComponent = (ProfilePalmComponent) ViewBindings.findChildViewById(view, i);
                                                                if (profilePalmComponent != null) {
                                                                    return new ActivityFreeSpeakingRewardBinding((ConstraintLayout) view, imageButton, nestedScrollView, button, edgeToEdgeConstraintLayout, textView, gradientProgress, textView2, textView3, gradientProgress2, textView4, linearLayout, button2, imageViewProgressComponent, textView5, profilePalmComponent);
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
