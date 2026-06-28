package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.NestedScrollableConstraintLayout;
import com.lolaspeak.lolaspeak.modules.main.components.GiftBadge;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;

/* loaded from: classes3.dex */
public final class FragmentGrammarBinding implements ViewBinding {
    public final FrameLayout badgesContainer;
    public final View chevronIconCollapse;
    public final View chevronIconExpand;
    public final FrameLayout currentGrammarLevelContainer;
    public final ProgressBar currentGrammarLevelProgressBar;
    public final TextView currentGrammarLevelTextView;
    public final GrammarCurrentTopicBannerBinding currentTopicBanner;
    public final GiftBadge giftBadge;
    public final ViewPager2 grammarLevelPager;
    public final NestedScrollableConstraintLayout grammarLevelPagerContainer;
    public final EdgeToEdgeConstraintLayout headerContainer;
    public final EdgeToEdgeConstraintLayout loader;
    public final CircularProgressIndicator loaderProgress;
    public final TextView noResultText;
    public final PaywallBadge paywallBadge;
    public final ImageButton profileButton;
    private final ConstraintLayout rootView;
    public final TextView searchCancelButton;
    public final ImageButton searchOpenButton;
    public final RecyclerView searchRecyclerView;
    public final EditText searchTextInput;
    public final TextView titleText;
    public final RecyclerView topicsRecyclerView;

    private FragmentGrammarBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, View view, View view2, FrameLayout frameLayout2, ProgressBar progressBar, TextView textView, GrammarCurrentTopicBannerBinding grammarCurrentTopicBannerBinding, GiftBadge giftBadge, ViewPager2 viewPager2, NestedScrollableConstraintLayout nestedScrollableConstraintLayout, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout2, CircularProgressIndicator circularProgressIndicator, TextView textView2, PaywallBadge paywallBadge, ImageButton imageButton, TextView textView3, ImageButton imageButton2, RecyclerView recyclerView, EditText editText, TextView textView4, RecyclerView recyclerView2) {
        this.rootView = constraintLayout;
        this.badgesContainer = frameLayout;
        this.chevronIconCollapse = view;
        this.chevronIconExpand = view2;
        this.currentGrammarLevelContainer = frameLayout2;
        this.currentGrammarLevelProgressBar = progressBar;
        this.currentGrammarLevelTextView = textView;
        this.currentTopicBanner = grammarCurrentTopicBannerBinding;
        this.giftBadge = giftBadge;
        this.grammarLevelPager = viewPager2;
        this.grammarLevelPagerContainer = nestedScrollableConstraintLayout;
        this.headerContainer = edgeToEdgeConstraintLayout;
        this.loader = edgeToEdgeConstraintLayout2;
        this.loaderProgress = circularProgressIndicator;
        this.noResultText = textView2;
        this.paywallBadge = paywallBadge;
        this.profileButton = imageButton;
        this.searchCancelButton = textView3;
        this.searchOpenButton = imageButton2;
        this.searchRecyclerView = recyclerView;
        this.searchTextInput = editText;
        this.titleText = textView4;
        this.topicsRecyclerView = recyclerView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentGrammarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentGrammarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_grammar, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentGrammarBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.badgesContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.chevronIconCollapse))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.chevronIconExpand))) != null) {
            i = R.id.currentGrammarLevelContainer;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout2 != null) {
                i = R.id.currentGrammarLevelProgressBar;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                if (progressBar != null) {
                    i = R.id.currentGrammarLevelTextView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.currentTopicBanner))) != null) {
                        GrammarCurrentTopicBannerBinding bind = GrammarCurrentTopicBannerBinding.bind(findChildViewById3);
                        i = R.id.giftBadge;
                        GiftBadge giftBadge = (GiftBadge) ViewBindings.findChildViewById(view, i);
                        if (giftBadge != null) {
                            i = R.id.grammarLevelPager;
                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                            if (viewPager2 != null) {
                                i = R.id.grammarLevelPagerContainer;
                                NestedScrollableConstraintLayout nestedScrollableConstraintLayout = (NestedScrollableConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (nestedScrollableConstraintLayout != null) {
                                    i = R.id.headerContainer;
                                    EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (edgeToEdgeConstraintLayout != null) {
                                        i = R.id.loader;
                                        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout2 = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (edgeToEdgeConstraintLayout2 != null) {
                                            i = R.id.loaderProgress;
                                            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
                                            if (circularProgressIndicator != null) {
                                                i = R.id.noResultText;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView2 != null) {
                                                    i = R.id.paywallBadge;
                                                    PaywallBadge paywallBadge = (PaywallBadge) ViewBindings.findChildViewById(view, i);
                                                    if (paywallBadge != null) {
                                                        i = R.id.profileButton;
                                                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton != null) {
                                                            i = R.id.searchCancelButton;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView3 != null) {
                                                                i = R.id.searchOpenButton;
                                                                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton2 != null) {
                                                                    i = R.id.searchRecyclerView;
                                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                    if (recyclerView != null) {
                                                                        i = R.id.searchTextInput;
                                                                        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                                                        if (editText != null) {
                                                                            i = R.id.titleText;
                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView4 != null) {
                                                                                i = R.id.topicsRecyclerView;
                                                                                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                                if (recyclerView2 != null) {
                                                                                    return new FragmentGrammarBinding((ConstraintLayout) view, frameLayout, findChildViewById, findChildViewById2, frameLayout2, progressBar, textView, bind, giftBadge, viewPager2, nestedScrollableConstraintLayout, edgeToEdgeConstraintLayout, edgeToEdgeConstraintLayout2, circularProgressIndicator, textView2, paywallBadge, imageButton, textView3, imageButton2, recyclerView, editText, textView4, recyclerView2);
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
