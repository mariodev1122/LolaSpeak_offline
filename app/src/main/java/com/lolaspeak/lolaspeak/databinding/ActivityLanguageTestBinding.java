package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.StaticViewPager;
import com.lolaspeak.lolaspeak.components.TimerView;

/* loaded from: classes3.dex */
public final class ActivityLanguageTestBinding implements ViewBinding {
    public final LinearLayout bottomButtonsContainer;
    public final ImageButton closeButton;
    public final ViewPager2 grammarPager;
    public final GrammarTestInvitationBinding grammarTestInvitation;
    public final FrameLayout grammarTestInvitationContainer;
    public final GrammarTestResultsBinding grammarTestResults;
    public final FrameLayout grammarTestResultsContainer;
    public final ViewPager2 lexicalPager;
    public final LexicalTestInvitationBinding lexicalTestInvitation;
    public final FrameLayout lexicalTestInvitationContainer;
    public final LexicalTestResultsBinding lexicalTestResults;
    public final FrameLayout lexicalTestResultsContainer;
    public final LinearLayout loader;
    public final StaticViewPager mainPager;
    public final TextView mainTitleText;
    public final Button nextButton;
    public final LottieAnimationView prepareAnimation;
    public final ConstraintLayout prepareScreen;
    private final ConstraintLayout rootView;
    public final TextView skipButton;
    public final TimerView timerView;
    public final ViewPager2 vocabularyPager;
    public final ConstraintLayout vocabularyTestContainer;
    public final VocabularyTestResultsBinding vocabularyTestResults;
    public final FrameLayout vocabularyTestResultsContainer;

    private ActivityLanguageTestBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, ImageButton imageButton, ViewPager2 viewPager2, GrammarTestInvitationBinding grammarTestInvitationBinding, FrameLayout frameLayout, GrammarTestResultsBinding grammarTestResultsBinding, FrameLayout frameLayout2, ViewPager2 viewPager22, LexicalTestInvitationBinding lexicalTestInvitationBinding, FrameLayout frameLayout3, LexicalTestResultsBinding lexicalTestResultsBinding, FrameLayout frameLayout4, LinearLayout linearLayout2, StaticViewPager staticViewPager, TextView textView, Button button, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, TextView textView2, TimerView timerView, ViewPager2 viewPager23, ConstraintLayout constraintLayout3, VocabularyTestResultsBinding vocabularyTestResultsBinding, FrameLayout frameLayout5) {
        this.rootView = constraintLayout;
        this.bottomButtonsContainer = linearLayout;
        this.closeButton = imageButton;
        this.grammarPager = viewPager2;
        this.grammarTestInvitation = grammarTestInvitationBinding;
        this.grammarTestInvitationContainer = frameLayout;
        this.grammarTestResults = grammarTestResultsBinding;
        this.grammarTestResultsContainer = frameLayout2;
        this.lexicalPager = viewPager22;
        this.lexicalTestInvitation = lexicalTestInvitationBinding;
        this.lexicalTestInvitationContainer = frameLayout3;
        this.lexicalTestResults = lexicalTestResultsBinding;
        this.lexicalTestResultsContainer = frameLayout4;
        this.loader = linearLayout2;
        this.mainPager = staticViewPager;
        this.mainTitleText = textView;
        this.nextButton = button;
        this.prepareAnimation = lottieAnimationView;
        this.prepareScreen = constraintLayout2;
        this.skipButton = textView2;
        this.timerView = timerView;
        this.vocabularyPager = viewPager23;
        this.vocabularyTestContainer = constraintLayout3;
        this.vocabularyTestResults = vocabularyTestResultsBinding;
        this.vocabularyTestResultsContainer = frameLayout5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityLanguageTestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLanguageTestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_language_test, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityLanguageTestBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        int i = R.id.bottomButtonsContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.grammarPager;
                ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                if (viewPager2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.grammarTestInvitation))) != null) {
                    GrammarTestInvitationBinding bind = GrammarTestInvitationBinding.bind(findChildViewById);
                    i = R.id.grammarTestInvitationContainer;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.grammarTestResults))) != null) {
                        GrammarTestResultsBinding bind2 = GrammarTestResultsBinding.bind(findChildViewById2);
                        i = R.id.grammarTestResultsContainer;
                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout2 != null) {
                            i = R.id.lexicalPager;
                            ViewPager2 viewPager22 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                            if (viewPager22 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.lexicalTestInvitation))) != null) {
                                LexicalTestInvitationBinding bind3 = LexicalTestInvitationBinding.bind(findChildViewById3);
                                i = R.id.lexicalTestInvitationContainer;
                                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout3 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.lexicalTestResults))) != null) {
                                    LexicalTestResultsBinding bind4 = LexicalTestResultsBinding.bind(findChildViewById4);
                                    i = R.id.lexicalTestResultsContainer;
                                    FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                    if (frameLayout4 != null) {
                                        i = R.id.loader;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.mainPager;
                                            StaticViewPager staticViewPager = (StaticViewPager) ViewBindings.findChildViewById(view, i);
                                            if (staticViewPager != null) {
                                                i = R.id.mainTitleText;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.nextButton;
                                                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                                                    if (button != null) {
                                                        i = R.id.prepareAnimation;
                                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                        if (lottieAnimationView != null) {
                                                            i = R.id.prepareScreen;
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                            if (constraintLayout != null) {
                                                                i = R.id.skipButton;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.timerView;
                                                                    TimerView timerView = (TimerView) ViewBindings.findChildViewById(view, i);
                                                                    if (timerView != null) {
                                                                        i = R.id.vocabularyPager;
                                                                        ViewPager2 viewPager23 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                                                                        if (viewPager23 != null) {
                                                                            i = R.id.vocabularyTestContainer;
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (constraintLayout2 != null && (findChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.vocabularyTestResults))) != null) {
                                                                                VocabularyTestResultsBinding bind5 = VocabularyTestResultsBinding.bind(findChildViewById5);
                                                                                i = R.id.vocabularyTestResultsContainer;
                                                                                FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                if (frameLayout5 != null) {
                                                                                    return new ActivityLanguageTestBinding((ConstraintLayout) view, linearLayout, imageButton, viewPager2, bind, frameLayout, bind2, frameLayout2, viewPager22, bind3, frameLayout3, bind4, frameLayout4, linearLayout2, staticViewPager, textView, button, lottieAnimationView, constraintLayout, textView2, timerView, viewPager23, constraintLayout2, bind5, frameLayout5);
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
