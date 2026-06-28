package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.halloffame.components.HallOfFameAchievementsContainer;

/* loaded from: classes3.dex */
public final class ActivityHallOfFameBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final NestedScrollView contentScrollView;
    public final FrameLayout loader;
    public final HallOfFameAchievementsContainer lordOfTimeContainer;
    public final RecyclerView lordOfTimeRecyclerView;
    public final HallOfFameAchievementsContainer loscarAwardsContainer;
    public final RecyclerView loscarAwardsRecyclerView;
    public final HallOfFameAchievementsContainer pronunciationGuruContainer;
    public final RecyclerView pronunciationGuruRecyclerView;
    private final FrameLayout rootView;
    public final HallOfFameAchievementsContainer speakingMasterContainer;
    public final RecyclerView speakingMasterRecyclerView;
    public final HallOfFameAchievementsContainer streakPowerContainer;
    public final RecyclerView streakPowerRecyclerView;
    public final TextView title;

    private ActivityHallOfFameBinding(FrameLayout frameLayout, ImageButton imageButton, NestedScrollView nestedScrollView, FrameLayout frameLayout2, HallOfFameAchievementsContainer hallOfFameAchievementsContainer, RecyclerView recyclerView, HallOfFameAchievementsContainer hallOfFameAchievementsContainer2, RecyclerView recyclerView2, HallOfFameAchievementsContainer hallOfFameAchievementsContainer3, RecyclerView recyclerView3, HallOfFameAchievementsContainer hallOfFameAchievementsContainer4, RecyclerView recyclerView4, HallOfFameAchievementsContainer hallOfFameAchievementsContainer5, RecyclerView recyclerView5, TextView textView) {
        this.rootView = frameLayout;
        this.closeButton = imageButton;
        this.contentScrollView = nestedScrollView;
        this.loader = frameLayout2;
        this.lordOfTimeContainer = hallOfFameAchievementsContainer;
        this.lordOfTimeRecyclerView = recyclerView;
        this.loscarAwardsContainer = hallOfFameAchievementsContainer2;
        this.loscarAwardsRecyclerView = recyclerView2;
        this.pronunciationGuruContainer = hallOfFameAchievementsContainer3;
        this.pronunciationGuruRecyclerView = recyclerView3;
        this.speakingMasterContainer = hallOfFameAchievementsContainer4;
        this.speakingMasterRecyclerView = recyclerView4;
        this.streakPowerContainer = hallOfFameAchievementsContainer5;
        this.streakPowerRecyclerView = recyclerView5;
        this.title = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityHallOfFameBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityHallOfFameBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_hall_of_fame, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityHallOfFameBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.contentScrollView;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
            if (nestedScrollView != null) {
                i = R.id.loader;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.lordOfTimeContainer;
                    HallOfFameAchievementsContainer hallOfFameAchievementsContainer = (HallOfFameAchievementsContainer) ViewBindings.findChildViewById(view, i);
                    if (hallOfFameAchievementsContainer != null) {
                        i = R.id.lordOfTimeRecyclerView;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            i = R.id.loscarAwardsContainer;
                            HallOfFameAchievementsContainer hallOfFameAchievementsContainer2 = (HallOfFameAchievementsContainer) ViewBindings.findChildViewById(view, i);
                            if (hallOfFameAchievementsContainer2 != null) {
                                i = R.id.loscarAwardsRecyclerView;
                                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                if (recyclerView2 != null) {
                                    i = R.id.pronunciationGuruContainer;
                                    HallOfFameAchievementsContainer hallOfFameAchievementsContainer3 = (HallOfFameAchievementsContainer) ViewBindings.findChildViewById(view, i);
                                    if (hallOfFameAchievementsContainer3 != null) {
                                        i = R.id.pronunciationGuruRecyclerView;
                                        RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                        if (recyclerView3 != null) {
                                            i = R.id.speakingMasterContainer;
                                            HallOfFameAchievementsContainer hallOfFameAchievementsContainer4 = (HallOfFameAchievementsContainer) ViewBindings.findChildViewById(view, i);
                                            if (hallOfFameAchievementsContainer4 != null) {
                                                i = R.id.speakingMasterRecyclerView;
                                                RecyclerView recyclerView4 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                if (recyclerView4 != null) {
                                                    i = R.id.streakPowerContainer;
                                                    HallOfFameAchievementsContainer hallOfFameAchievementsContainer5 = (HallOfFameAchievementsContainer) ViewBindings.findChildViewById(view, i);
                                                    if (hallOfFameAchievementsContainer5 != null) {
                                                        i = R.id.streakPowerRecyclerView;
                                                        RecyclerView recyclerView5 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                        if (recyclerView5 != null) {
                                                            i = R.id.title;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView != null) {
                                                                return new ActivityHallOfFameBinding((FrameLayout) view, imageButton, nestedScrollView, frameLayout, hallOfFameAchievementsContainer, recyclerView, hallOfFameAchievementsContainer2, recyclerView2, hallOfFameAchievementsContainer3, recyclerView3, hallOfFameAchievementsContainer4, recyclerView4, hallOfFameAchievementsContainer5, recyclerView5, textView);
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
