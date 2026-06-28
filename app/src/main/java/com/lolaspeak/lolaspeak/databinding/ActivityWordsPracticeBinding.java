package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;

/* loaded from: classes3.dex */
public final class ActivityWordsPracticeBinding implements ViewBinding {
    public final ImageView bottomGradient;
    public final ImageButton closeButton;
    public final PracticeCounterComponent counter;
    public final ImageButton issueButton;
    public final FrameLayout loader;
    public final FrameLayout nextButton;
    public final TextView nextButtonText;
    private final ConstraintLayout rootView;
    public final SegmentedProgressBar segmentedProgressBar;
    public final WordsSpacedRepetitionModalBinding spacedRepetitionModal;
    public final TextView theoryButton;
    public final ViewPager2 wordsTaskPager;

    private ActivityWordsPracticeBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageButton imageButton, PracticeCounterComponent practiceCounterComponent, ImageButton imageButton2, FrameLayout frameLayout, FrameLayout frameLayout2, TextView textView, SegmentedProgressBar segmentedProgressBar, WordsSpacedRepetitionModalBinding wordsSpacedRepetitionModalBinding, TextView textView2, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.bottomGradient = imageView;
        this.closeButton = imageButton;
        this.counter = practiceCounterComponent;
        this.issueButton = imageButton2;
        this.loader = frameLayout;
        this.nextButton = frameLayout2;
        this.nextButtonText = textView;
        this.segmentedProgressBar = segmentedProgressBar;
        this.spacedRepetitionModal = wordsSpacedRepetitionModalBinding;
        this.theoryButton = textView2;
        this.wordsTaskPager = viewPager2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityWordsPracticeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWordsPracticeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_words_practice, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityWordsPracticeBinding bind(View view) {
        View findChildViewById;
        int i = R.id.bottomGradient;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.counter;
                PracticeCounterComponent practiceCounterComponent = (PracticeCounterComponent) ViewBindings.findChildViewById(view, i);
                if (practiceCounterComponent != null) {
                    i = R.id.issueButton;
                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton2 != null) {
                        i = R.id.loader;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.nextButton;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout2 != null) {
                                i = R.id.nextButtonText;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.segmentedProgressBar;
                                    SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                                    if (segmentedProgressBar != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.spacedRepetitionModal))) != null) {
                                        WordsSpacedRepetitionModalBinding bind = WordsSpacedRepetitionModalBinding.bind(findChildViewById);
                                        i = R.id.theoryButton;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            i = R.id.wordsTaskPager;
                                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                                            if (viewPager2 != null) {
                                                return new ActivityWordsPracticeBinding((ConstraintLayout) view, imageView, imageButton, practiceCounterComponent, imageButton2, frameLayout, frameLayout2, textView, segmentedProgressBar, bind, textView2, viewPager2);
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
