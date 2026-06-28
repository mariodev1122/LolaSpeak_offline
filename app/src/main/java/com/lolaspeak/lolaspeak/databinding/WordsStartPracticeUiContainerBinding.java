package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class WordsStartPracticeUiContainerBinding implements ViewBinding {
    public final LinearLayout inProgressButton;
    public final TextView inProgressTextView;
    public final TextView inProgressTodayTextView;
    public final LinearLayout learnedButton;
    public final TextView learnedTextView;
    public final TextView learnedTodayTextView;
    private final ConstraintLayout rootView;
    public final Space space16;
    public final LinearLayout startButton;
    public final View startButtonLockIcon;
    public final TextView startButtonText;
    public final ImageButton wordsCountButton;
    public final TextView wordsTimerTextView;

    private WordsStartPracticeUiContainerBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, TextView textView3, TextView textView4, Space space, LinearLayout linearLayout3, View view, TextView textView5, ImageButton imageButton, TextView textView6) {
        this.rootView = constraintLayout;
        this.inProgressButton = linearLayout;
        this.inProgressTextView = textView;
        this.inProgressTodayTextView = textView2;
        this.learnedButton = linearLayout2;
        this.learnedTextView = textView3;
        this.learnedTodayTextView = textView4;
        this.space16 = space;
        this.startButton = linearLayout3;
        this.startButtonLockIcon = view;
        this.startButtonText = textView5;
        this.wordsCountButton = imageButton;
        this.wordsTimerTextView = textView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsStartPracticeUiContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsStartPracticeUiContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_start_practice_ui_container, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsStartPracticeUiContainerBinding bind(View view) {
        View findChildViewById;
        int i = R.id.inProgressButton;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.inProgressTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.inProgressTodayTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.learnedButton;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.learnedTextView;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.learnedTodayTextView;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.space16;
                                Space space = (Space) ViewBindings.findChildViewById(view, i);
                                if (space != null) {
                                    i = R.id.startButton;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.startButtonLockIcon))) != null) {
                                        i = R.id.startButtonText;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView5 != null) {
                                            i = R.id.wordsCountButton;
                                            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton != null) {
                                                i = R.id.wordsTimerTextView;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView6 != null) {
                                                    return new WordsStartPracticeUiContainerBinding((ConstraintLayout) view, linearLayout, textView, textView2, linearLayout2, textView3, textView4, space, linearLayout3, findChildViewById, textView5, imageButton, textView6);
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
