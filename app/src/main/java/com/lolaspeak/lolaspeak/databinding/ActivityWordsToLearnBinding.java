package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;

/* loaded from: classes3.dex */
public final class ActivityWordsToLearnBinding implements ViewBinding {
    public final ConstraintLayout buttonsContainer;
    public final ImageButton closeButton;
    public final ImageButton issueButton;
    public final Button learnButton;
    public final LinearLayout loader;
    public final WordsToLearnNoMoreWordsModalBinding noMoreWordsModal;
    private final ConstraintLayout rootView;
    public final SegmentedProgressBar segmentedProgressBar;
    public final TextView selectedWordsCount;
    public final Button skipButton;
    public final TextView slash;
    public final TextView totalWordsCount;
    public final LinearLayout wordsCountContainer;
    public final ViewPager2 wordsPager;

    private ActivityWordsToLearnBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageButton imageButton, ImageButton imageButton2, Button button, LinearLayout linearLayout, WordsToLearnNoMoreWordsModalBinding wordsToLearnNoMoreWordsModalBinding, SegmentedProgressBar segmentedProgressBar, TextView textView, Button button2, TextView textView2, TextView textView3, LinearLayout linearLayout2, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.buttonsContainer = constraintLayout2;
        this.closeButton = imageButton;
        this.issueButton = imageButton2;
        this.learnButton = button;
        this.loader = linearLayout;
        this.noMoreWordsModal = wordsToLearnNoMoreWordsModalBinding;
        this.segmentedProgressBar = segmentedProgressBar;
        this.selectedWordsCount = textView;
        this.skipButton = button2;
        this.slash = textView2;
        this.totalWordsCount = textView3;
        this.wordsCountContainer = linearLayout2;
        this.wordsPager = viewPager2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityWordsToLearnBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWordsToLearnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_words_to_learn, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityWordsToLearnBinding bind(View view) {
        View findChildViewById;
        int i = R.id.buttonsContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.issueButton;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.learnButton;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.loader;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.noMoreWordsModal))) != null) {
                            WordsToLearnNoMoreWordsModalBinding bind = WordsToLearnNoMoreWordsModalBinding.bind(findChildViewById);
                            i = R.id.segmentedProgressBar;
                            SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                            if (segmentedProgressBar != null) {
                                i = R.id.selectedWordsCount;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.skipButton;
                                    Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                    if (button2 != null) {
                                        i = R.id.slash;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            i = R.id.totalWordsCount;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.wordsCountContainer;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout2 != null) {
                                                    i = R.id.wordsPager;
                                                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                                                    if (viewPager2 != null) {
                                                        return new ActivityWordsToLearnBinding((ConstraintLayout) view, constraintLayout, imageButton, imageButton2, button, linearLayout, bind, segmentedProgressBar, textView, button2, textView2, textView3, linearLayout2, viewPager2);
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
