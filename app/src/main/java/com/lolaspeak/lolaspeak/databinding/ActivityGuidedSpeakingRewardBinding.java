package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ArcProgress;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class ActivityGuidedSpeakingRewardBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final Button continueButton;
    public final GradientProgress grammarProgress;
    public final BitmapShaderTextView grammarScore;
    public final LinearLayout meaningAndGrammarContainer;
    public final GradientProgress meaningProgress;
    public final BitmapShaderTextView meaningScore;
    private final EdgeToEdgeConstraintLayout rootView;
    public final ArcProgress totalProgress;
    public final BitmapShaderTextView totalScore;
    public final TextView tryAgain;

    private ActivityGuidedSpeakingRewardBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, Button button, GradientProgress gradientProgress, BitmapShaderTextView bitmapShaderTextView, LinearLayout linearLayout, GradientProgress gradientProgress2, BitmapShaderTextView bitmapShaderTextView2, ArcProgress arcProgress, BitmapShaderTextView bitmapShaderTextView3, TextView textView) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.grammarProgress = gradientProgress;
        this.grammarScore = bitmapShaderTextView;
        this.meaningAndGrammarContainer = linearLayout;
        this.meaningProgress = gradientProgress2;
        this.meaningScore = bitmapShaderTextView2;
        this.totalProgress = arcProgress;
        this.totalScore = bitmapShaderTextView3;
        this.tryAgain = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityGuidedSpeakingRewardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGuidedSpeakingRewardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_guided_speaking_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityGuidedSpeakingRewardBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.continueButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.grammarProgress;
                GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                if (gradientProgress != null) {
                    i = R.id.grammarScore;
                    BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                    if (bitmapShaderTextView != null) {
                        i = R.id.meaningAndGrammarContainer;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.meaningProgress;
                            GradientProgress gradientProgress2 = (GradientProgress) ViewBindings.findChildViewById(view, i);
                            if (gradientProgress2 != null) {
                                i = R.id.meaningScore;
                                BitmapShaderTextView bitmapShaderTextView2 = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                                if (bitmapShaderTextView2 != null) {
                                    i = R.id.totalProgress;
                                    ArcProgress arcProgress = (ArcProgress) ViewBindings.findChildViewById(view, i);
                                    if (arcProgress != null) {
                                        i = R.id.totalScore;
                                        BitmapShaderTextView bitmapShaderTextView3 = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                                        if (bitmapShaderTextView3 != null) {
                                            i = R.id.tryAgain;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView != null) {
                                                return new ActivityGuidedSpeakingRewardBinding((EdgeToEdgeConstraintLayout) view, imageButton, button, gradientProgress, bitmapShaderTextView, linearLayout, gradientProgress2, bitmapShaderTextView2, arcProgress, bitmapShaderTextView3, textView);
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
