package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.aitsuki.swipe.SwipeMenuRecyclerView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ActivityWordsListBinding implements ViewBinding {
    public final ConstraintLayout contentContainer;
    public final LinearLayout loader;
    public final TextView noItemsMessageText;
    private final ConstraintLayout rootView;
    public final LinearLayout startButton;
    public final View startButtonLockIcon;
    public final TextView startButtonText;
    public final SwipeMenuRecyclerView wordsRecyclerView;
    public final TextView wordsTimerTextView;

    private ActivityWordsListBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, View view, TextView textView2, SwipeMenuRecyclerView swipeMenuRecyclerView, TextView textView3) {
        this.rootView = constraintLayout;
        this.contentContainer = constraintLayout2;
        this.loader = linearLayout;
        this.noItemsMessageText = textView;
        this.startButton = linearLayout2;
        this.startButtonLockIcon = view;
        this.startButtonText = textView2;
        this.wordsRecyclerView = swipeMenuRecyclerView;
        this.wordsTimerTextView = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityWordsListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWordsListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_words_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityWordsListBinding bind(View view) {
        View findChildViewById;
        int i = R.id.contentContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.loader;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.noItemsMessageText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.startButton;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.startButtonLockIcon))) != null) {
                        i = R.id.startButtonText;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.wordsRecyclerView;
                            SwipeMenuRecyclerView swipeMenuRecyclerView = (SwipeMenuRecyclerView) ViewBindings.findChildViewById(view, i);
                            if (swipeMenuRecyclerView != null) {
                                i = R.id.wordsTimerTextView;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    return new ActivityWordsListBinding((ConstraintLayout) view, constraintLayout, linearLayout, textView, linearLayout2, findChildViewById, textView2, swipeMenuRecyclerView, textView3);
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
