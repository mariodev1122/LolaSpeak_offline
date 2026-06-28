package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.StaticViewPager;

/* loaded from: classes3.dex */
public final class ActivityRewardBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final ActivityRewardCorrectWordsScreenBinding correctWordsScreen;
    public final ActivityRewardPronunciationScoreBinding pronunciationScoreScreen;
    private final ConstraintLayout rootView;
    public final ActivityRewardSmoothnessAndIntonationScreenBinding smoothnessIntonationScreen;
    public final TextView tryAgain;
    public final StaticViewPager viewPager;

    private ActivityRewardBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding, ActivityRewardPronunciationScoreBinding activityRewardPronunciationScoreBinding, ActivityRewardSmoothnessAndIntonationScreenBinding activityRewardSmoothnessAndIntonationScreenBinding, TextView textView, StaticViewPager staticViewPager) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.correctWordsScreen = activityRewardCorrectWordsScreenBinding;
        this.pronunciationScoreScreen = activityRewardPronunciationScoreBinding;
        this.smoothnessIntonationScreen = activityRewardSmoothnessAndIntonationScreenBinding;
        this.tryAgain = textView;
        this.viewPager = staticViewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityRewardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityRewardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityRewardBinding bind(View view) {
        View findChildViewById;
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.correct_words_screen))) != null) {
            ActivityRewardCorrectWordsScreenBinding bind = ActivityRewardCorrectWordsScreenBinding.bind(findChildViewById);
            i = R.id.pronunciation_score_screen;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                ActivityRewardPronunciationScoreBinding bind2 = ActivityRewardPronunciationScoreBinding.bind(findChildViewById2);
                i = R.id.smoothness_intonation_screen;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    ActivityRewardSmoothnessAndIntonationScreenBinding bind3 = ActivityRewardSmoothnessAndIntonationScreenBinding.bind(findChildViewById3);
                    i = R.id.tryAgain;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.viewPager;
                        StaticViewPager staticViewPager = (StaticViewPager) ViewBindings.findChildViewById(view, i);
                        if (staticViewPager != null) {
                            return new ActivityRewardBinding((ConstraintLayout) view, imageButton, bind, bind2, bind3, textView, staticViewPager);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
