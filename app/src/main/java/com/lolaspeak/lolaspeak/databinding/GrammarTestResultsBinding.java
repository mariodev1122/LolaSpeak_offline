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
public final class GrammarTestResultsBinding implements ViewBinding {
    public final View bottomEndInset;
    public final View bottomStartInset;
    public final TextView estimatedText;
    public final TextView nextLevel;
    public final TextView nextLevelDate;
    public final TextView nextLevelMonth;
    public final TextView nextMilestoneText;
    public final LottieAnimationView resultsAnimation;
    private final ConstraintLayout rootView;
    public final TextView todayLevel;
    public final TextView todayText;
    public final View topEndInset;
    public final View topStartInset;

    private GrammarTestResultsBinding(ConstraintLayout constraintLayout, View view, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, LottieAnimationView lottieAnimationView, TextView textView6, TextView textView7, View view3, View view4) {
        this.rootView = constraintLayout;
        this.bottomEndInset = view;
        this.bottomStartInset = view2;
        this.estimatedText = textView;
        this.nextLevel = textView2;
        this.nextLevelDate = textView3;
        this.nextLevelMonth = textView4;
        this.nextMilestoneText = textView5;
        this.resultsAnimation = lottieAnimationView;
        this.todayLevel = textView6;
        this.todayText = textView7;
        this.topEndInset = view3;
        this.topStartInset = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static GrammarTestResultsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GrammarTestResultsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.grammar_test_results, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GrammarTestResultsBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.bottomEndInset;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.bottomStartInset))) != null) {
            i = R.id.estimatedText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.nextLevel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.nextLevelDate;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.nextLevelMonth;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.nextMilestoneText;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView5 != null) {
                                i = R.id.resultsAnimation;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                if (lottieAnimationView != null) {
                                    i = R.id.todayLevel;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView6 != null) {
                                        i = R.id.todayText;
                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView7 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.topEndInset))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.topStartInset))) != null) {
                                            return new GrammarTestResultsBinding((ConstraintLayout) view, findChildViewById4, findChildViewById, textView, textView2, textView3, textView4, textView5, lottieAnimationView, textView6, textView7, findChildViewById2, findChildViewById3);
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
