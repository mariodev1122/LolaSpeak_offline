package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class VocabularyTestResultsBinding implements ViewBinding {
    public final View bottomEndInset;
    public final View bottomStartInset;
    public final TextView estimatedText;
    public final TextView nextMilestoneText;
    public final TextView nextWordsCount;
    public final TextView nextWordsDate;
    public final TextView nextWordsMonth;
    public final TextView nextWordsText;
    public final LottieAnimationView resultsAnimation;
    private final ConstraintLayout rootView;
    public final TextView todayText;
    public final TextView todayWordsCount;
    public final TextView todayWordsText;
    public final View topEndInset;
    public final View topStartInset;

    private VocabularyTestResultsBinding(ConstraintLayout constraintLayout, View view, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LottieAnimationView lottieAnimationView, TextView textView7, TextView textView8, TextView textView9, View view3, View view4) {
        this.rootView = constraintLayout;
        this.bottomEndInset = view;
        this.bottomStartInset = view2;
        this.estimatedText = textView;
        this.nextMilestoneText = textView2;
        this.nextWordsCount = textView3;
        this.nextWordsDate = textView4;
        this.nextWordsMonth = textView5;
        this.nextWordsText = textView6;
        this.resultsAnimation = lottieAnimationView;
        this.todayText = textView7;
        this.todayWordsCount = textView8;
        this.todayWordsText = textView9;
        this.topEndInset = view3;
        this.topStartInset = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static VocabularyTestResultsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VocabularyTestResultsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.vocabulary_test_results, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static VocabularyTestResultsBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.bottomEndInset;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.bottomStartInset))) != null) {
            i = R.id.estimatedText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.nextMilestoneText;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.nextWordsCount;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.nextWordsDate;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.nextWordsMonth;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView5 != null) {
                                i = R.id.nextWordsText;
                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView6 != null) {
                                    i = R.id.resultsAnimation;
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                    if (lottieAnimationView != null) {
                                        i = R.id.todayText;
                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView7 != null) {
                                            i = R.id.todayWordsCount;
                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView8 != null) {
                                                i = R.id.todayWordsText;
                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView9 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.topEndInset))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.topStartInset))) != null) {
                                                    return new VocabularyTestResultsBinding((ConstraintLayout) view, findChildViewById4, findChildViewById, textView, textView2, textView3, textView4, textView5, textView6, lottieAnimationView, textView7, textView8, textView9, findChildViewById2, findChildViewById3);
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
