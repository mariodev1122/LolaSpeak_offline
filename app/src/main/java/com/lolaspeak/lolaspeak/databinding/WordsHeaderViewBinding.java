package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.NestedScrollableHost;
import com.lolaspeak.lolaspeak.modules.main.components.GiftBadge;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;

/* loaded from: classes3.dex */
public final class WordsHeaderViewBinding implements ViewBinding {
    public final RecyclerView achievementRecyclerView;
    public final NestedScrollableHost achievementsContainer;
    public final FrameLayout badgesContainer;
    public final GiftBadge giftBadge;
    public final EdgeToEdgeConstraintLayout headerContainer;
    public final PaywallBadge paywallBadge;
    public final ImageButton profileButton;
    private final ConstraintLayout rootView;
    public final WordsStartPracticeUiContainerBinding wordsStartPracticeUiContainer;

    private WordsHeaderViewBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, NestedScrollableHost nestedScrollableHost, FrameLayout frameLayout, GiftBadge giftBadge, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, PaywallBadge paywallBadge, ImageButton imageButton, WordsStartPracticeUiContainerBinding wordsStartPracticeUiContainerBinding) {
        this.rootView = constraintLayout;
        this.achievementRecyclerView = recyclerView;
        this.achievementsContainer = nestedScrollableHost;
        this.badgesContainer = frameLayout;
        this.giftBadge = giftBadge;
        this.headerContainer = edgeToEdgeConstraintLayout;
        this.paywallBadge = paywallBadge;
        this.profileButton = imageButton;
        this.wordsStartPracticeUiContainer = wordsStartPracticeUiContainerBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsHeaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_header_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsHeaderViewBinding bind(View view) {
        View findChildViewById;
        int i = R.id.achievementRecyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.achievementsContainer;
            NestedScrollableHost nestedScrollableHost = (NestedScrollableHost) ViewBindings.findChildViewById(view, i);
            if (nestedScrollableHost != null) {
                i = R.id.badgesContainer;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.giftBadge;
                    GiftBadge giftBadge = (GiftBadge) ViewBindings.findChildViewById(view, i);
                    if (giftBadge != null) {
                        i = R.id.headerContainer;
                        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (edgeToEdgeConstraintLayout != null) {
                            i = R.id.paywallBadge;
                            PaywallBadge paywallBadge = (PaywallBadge) ViewBindings.findChildViewById(view, i);
                            if (paywallBadge != null) {
                                i = R.id.profileButton;
                                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wordsStartPracticeUiContainer))) != null) {
                                    return new WordsHeaderViewBinding((ConstraintLayout) view, recyclerView, nestedScrollableHost, frameLayout, giftBadge, edgeToEdgeConstraintLayout, paywallBadge, imageButton, WordsStartPracticeUiContainerBinding.bind(findChildViewById));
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
