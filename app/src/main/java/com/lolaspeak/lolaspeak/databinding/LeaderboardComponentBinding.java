package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class LeaderboardComponentBinding implements ViewBinding {
    public final LinearLayout collapsedHeader;
    public final ConstraintLayout collapsedHeaderContent;
    public final ConstraintLayout expandedHeader;
    public final TextView hintTextView;
    public final ImageView leagueImageCollapsed;
    public final TextView leagueTitle;
    public final TextView leagueTitleCollapsed;
    public final ViewPager2 leaguesViewPager;
    public final FrameLayout leaguesViewPagerContainer;
    public final LeaderboardUserNoXpItemBinding noXpItemView;
    private final View rootView;
    public final ImageView starImage;
    public final ImageView starImageCollapsed;
    public final TextView timeLeftView;
    public final RecyclerView usersRecyclerView;

    private LeaderboardComponentBinding(View view, LinearLayout linearLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView, TextView textView2, TextView textView3, ViewPager2 viewPager2, FrameLayout frameLayout, LeaderboardUserNoXpItemBinding leaderboardUserNoXpItemBinding, ImageView imageView2, ImageView imageView3, TextView textView4, RecyclerView recyclerView) {
        this.rootView = view;
        this.collapsedHeader = linearLayout;
        this.collapsedHeaderContent = constraintLayout;
        this.expandedHeader = constraintLayout2;
        this.hintTextView = textView;
        this.leagueImageCollapsed = imageView;
        this.leagueTitle = textView2;
        this.leagueTitleCollapsed = textView3;
        this.leaguesViewPager = viewPager2;
        this.leaguesViewPagerContainer = frameLayout;
        this.noXpItemView = leaderboardUserNoXpItemBinding;
        this.starImage = imageView2;
        this.starImageCollapsed = imageView3;
        this.timeLeftView = textView4;
        this.usersRecyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static LeaderboardComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.leaderboard_component, viewGroup);
        return bind(viewGroup);
    }

    public static LeaderboardComponentBinding bind(View view) {
        View findChildViewById;
        int i = R.id.collapsedHeader;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.collapsedHeaderContent;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.expandedHeader;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout2 != null) {
                    i = R.id.hintTextView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.leagueImageCollapsed;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.leagueTitle;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.leagueTitleCollapsed;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.leaguesViewPager;
                                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                                    if (viewPager2 != null) {
                                        i = R.id.leaguesViewPagerContainer;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.noXpItemView))) != null) {
                                            LeaderboardUserNoXpItemBinding bind = LeaderboardUserNoXpItemBinding.bind(findChildViewById);
                                            i = R.id.starImage;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                i = R.id.starImageCollapsed;
                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView3 != null) {
                                                    i = R.id.timeLeftView;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        i = R.id.usersRecyclerView;
                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                        if (recyclerView != null) {
                                                            return new LeaderboardComponentBinding(view, linearLayout, constraintLayout, constraintLayout2, textView, imageView, textView2, textView3, viewPager2, frameLayout, bind, imageView2, imageView3, textView4, recyclerView);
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
