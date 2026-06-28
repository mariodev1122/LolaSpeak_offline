package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.RewardProgress;

/* loaded from: classes3.dex */
public final class LexicalTestResultsBinding implements ViewBinding {
    public final RewardProgress progressBar;
    private final ConstraintLayout rootView;
    public final TextView secondsLabel;
    public final TextView secondsNumber;
    public final TextView subtitleText;
    public final LinearLayout timeContainer;
    public final TextView titleText;

    private LexicalTestResultsBinding(ConstraintLayout constraintLayout, RewardProgress rewardProgress, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, TextView textView4) {
        this.rootView = constraintLayout;
        this.progressBar = rewardProgress;
        this.secondsLabel = textView;
        this.secondsNumber = textView2;
        this.subtitleText = textView3;
        this.timeContainer = linearLayout;
        this.titleText = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LexicalTestResultsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LexicalTestResultsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.lexical_test_results, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static LexicalTestResultsBinding bind(View view) {
        int i = R.id.progressBar;
        RewardProgress rewardProgress = (RewardProgress) ViewBindings.findChildViewById(view, i);
        if (rewardProgress != null) {
            i = R.id.secondsLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.secondsNumber;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.subtitleText;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.timeContainer;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.titleText;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                return new LexicalTestResultsBinding((ConstraintLayout) view, rewardProgress, textView, textView2, textView3, linearLayout, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
