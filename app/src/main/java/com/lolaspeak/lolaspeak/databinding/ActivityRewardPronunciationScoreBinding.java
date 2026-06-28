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
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.RewardProgress;

/* loaded from: classes3.dex */
public final class ActivityRewardPronunciationScoreBinding implements ViewBinding {
    public final BitmapShaderTextView advancedText;
    public final Button improvePronunciationButton;
    public final RewardProgress pronunciationScore;
    public final ImageButton pronunciationScoreContinueButton;
    public final TextView pronunciationScoreText;
    private final EdgeToEdgeConstraintLayout rootView;
    public final TextView skipPronunciationTextView;

    private ActivityRewardPronunciationScoreBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, BitmapShaderTextView bitmapShaderTextView, Button button, RewardProgress rewardProgress, ImageButton imageButton, TextView textView, TextView textView2) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.advancedText = bitmapShaderTextView;
        this.improvePronunciationButton = button;
        this.pronunciationScore = rewardProgress;
        this.pronunciationScoreContinueButton = imageButton;
        this.pronunciationScoreText = textView;
        this.skipPronunciationTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityRewardPronunciationScoreBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityRewardPronunciationScoreBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_reward_pronunciation_score, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityRewardPronunciationScoreBinding bind(View view) {
        int i = R.id.advancedText;
        BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
        if (bitmapShaderTextView != null) {
            i = R.id.improvePronunciationButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.pronunciationScore;
                RewardProgress rewardProgress = (RewardProgress) ViewBindings.findChildViewById(view, i);
                if (rewardProgress != null) {
                    i = R.id.pronunciationScoreContinueButton;
                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton != null) {
                        i = R.id.pronunciationScoreText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.skipPronunciationTextView;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new ActivityRewardPronunciationScoreBinding((EdgeToEdgeConstraintLayout) view, bitmapShaderTextView, button, rewardProgress, imageButton, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
