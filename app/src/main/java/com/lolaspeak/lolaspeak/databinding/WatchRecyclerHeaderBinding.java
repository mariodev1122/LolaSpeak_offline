package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.asksira.loopingviewpager.LoopingViewPager;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NestedScrollableHost;
import com.lolaspeak.lolaspeak.modules.main.components.GiftBadge;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;

/* loaded from: classes3.dex */
public final class WatchRecyclerHeaderBinding implements ViewBinding {
    public final FrameLayout badgesContainer;
    public final GiftBadge giftBadge;
    public final PaywallBadge paywallBadge;
    public final ImageButton profileButton;
    public final NestedScrollableHost recommendedVideosContainer;
    public final LoopingViewPager recommendedVideosPager;
    private final ConstraintLayout rootView;
    public final TabLayout tabLayout;

    private WatchRecyclerHeaderBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, GiftBadge giftBadge, PaywallBadge paywallBadge, ImageButton imageButton, NestedScrollableHost nestedScrollableHost, LoopingViewPager loopingViewPager, TabLayout tabLayout) {
        this.rootView = constraintLayout;
        this.badgesContainer = frameLayout;
        this.giftBadge = giftBadge;
        this.paywallBadge = paywallBadge;
        this.profileButton = imageButton;
        this.recommendedVideosContainer = nestedScrollableHost;
        this.recommendedVideosPager = loopingViewPager;
        this.tabLayout = tabLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WatchRecyclerHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WatchRecyclerHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.watch_recycler_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WatchRecyclerHeaderBinding bind(View view) {
        int i = R.id.badgesContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.giftBadge;
            GiftBadge giftBadge = (GiftBadge) ViewBindings.findChildViewById(view, i);
            if (giftBadge != null) {
                i = R.id.paywallBadge;
                PaywallBadge paywallBadge = (PaywallBadge) ViewBindings.findChildViewById(view, i);
                if (paywallBadge != null) {
                    i = R.id.profileButton;
                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton != null) {
                        i = R.id.recommendedVideosContainer;
                        NestedScrollableHost nestedScrollableHost = (NestedScrollableHost) ViewBindings.findChildViewById(view, i);
                        if (nestedScrollableHost != null) {
                            i = R.id.recommendedVideosPager;
                            LoopingViewPager loopingViewPager = (LoopingViewPager) ViewBindings.findChildViewById(view, i);
                            if (loopingViewPager != null) {
                                i = R.id.tabLayout;
                                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                                if (tabLayout != null) {
                                    return new WatchRecyclerHeaderBinding((ConstraintLayout) view, frameLayout, giftBadge, paywallBadge, imageButton, nestedScrollableHost, loopingViewPager, tabLayout);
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
