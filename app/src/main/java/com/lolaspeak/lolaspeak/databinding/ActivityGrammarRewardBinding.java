package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.RewardProgress;

/* loaded from: classes3.dex */
public final class ActivityGrammarRewardBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final Button continueButton;
    public final TextView finishTextView;
    public final RewardProgress progressBar;
    private final EdgeToEdgeConstraintLayout rootView;
    public final TextView titleLabel;
    public final TextView tryAgain;

    private ActivityGrammarRewardBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, Button button, TextView textView, RewardProgress rewardProgress, TextView textView2, TextView textView3) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.finishTextView = textView;
        this.progressBar = rewardProgress;
        this.titleLabel = textView2;
        this.tryAgain = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityGrammarRewardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGrammarRewardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_grammar_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityGrammarRewardBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.continueButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.finishTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.progressBar;
                    RewardProgress rewardProgress = (RewardProgress) ViewBindings.findChildViewById(view, i);
                    if (rewardProgress != null) {
                        i = R.id.titleLabel;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.tryAgain;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new ActivityGrammarRewardBinding((EdgeToEdgeConstraintLayout) view, imageButton, button, textView, rewardProgress, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
