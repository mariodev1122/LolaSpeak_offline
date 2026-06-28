package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NestedScrollableConstraintLayout;
import com.lolaspeak.lolaspeak.components.StaticViewPager;

/* loaded from: classes3.dex */
public final class ActivityFreeSpeakingBinding implements ViewBinding {
    public final RecyclerView categoriesRecyclerView;
    public final ImageButton closeButton;
    public final ViewPager2 freeSpeakingSelectedTopicItemPager;
    public final View freeSpeakingTopicItemNext;
    public final View freeSpeakingTopicItemPrev;
    public final NestedScrollableConstraintLayout freeSpeakingTopicItemsContainer;
    public final ImageView iconImage;
    public final FrameLayout loader;
    public final StaticViewPager mainPager;
    public final TextView programButton;
    public final RecyclerView programRecyclerView;
    private final FrameLayout rootView;
    public final LinearLayout startTopicItemButton;
    public final ImageView startTopicItemButtonLockIcon;
    public final TextView startTopicItemButtonText;
    public final LinearLayout titleContainer;
    public final TextView titleLabel;
    public final ConstraintLayout toggleButtonsContainer;
    public final TextView topicsButton;
    public final NestedScrollView topicsContentScrollView;
    public final TextView topicsLabel;

    private ActivityFreeSpeakingBinding(FrameLayout frameLayout, RecyclerView recyclerView, ImageButton imageButton, ViewPager2 viewPager2, View view, View view2, NestedScrollableConstraintLayout nestedScrollableConstraintLayout, ImageView imageView, FrameLayout frameLayout2, StaticViewPager staticViewPager, TextView textView, RecyclerView recyclerView2, LinearLayout linearLayout, ImageView imageView2, TextView textView2, LinearLayout linearLayout2, TextView textView3, ConstraintLayout constraintLayout, TextView textView4, NestedScrollView nestedScrollView, TextView textView5) {
        this.rootView = frameLayout;
        this.categoriesRecyclerView = recyclerView;
        this.closeButton = imageButton;
        this.freeSpeakingSelectedTopicItemPager = viewPager2;
        this.freeSpeakingTopicItemNext = view;
        this.freeSpeakingTopicItemPrev = view2;
        this.freeSpeakingTopicItemsContainer = nestedScrollableConstraintLayout;
        this.iconImage = imageView;
        this.loader = frameLayout2;
        this.mainPager = staticViewPager;
        this.programButton = textView;
        this.programRecyclerView = recyclerView2;
        this.startTopicItemButton = linearLayout;
        this.startTopicItemButtonLockIcon = imageView2;
        this.startTopicItemButtonText = textView2;
        this.titleContainer = linearLayout2;
        this.titleLabel = textView3;
        this.toggleButtonsContainer = constraintLayout;
        this.topicsButton = textView4;
        this.topicsContentScrollView = nestedScrollView;
        this.topicsLabel = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFreeSpeakingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityFreeSpeakingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_free_speaking, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityFreeSpeakingBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.categoriesRecyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.freeSpeakingSelectedTopicItemPager;
                ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                if (viewPager2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.freeSpeakingTopicItemNext))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.freeSpeakingTopicItemPrev))) != null) {
                    i = R.id.freeSpeakingTopicItemsContainer;
                    NestedScrollableConstraintLayout nestedScrollableConstraintLayout = (NestedScrollableConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (nestedScrollableConstraintLayout != null) {
                        i = R.id.iconImage;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.loader;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.mainPager;
                                StaticViewPager staticViewPager = (StaticViewPager) ViewBindings.findChildViewById(view, i);
                                if (staticViewPager != null) {
                                    i = R.id.programButton;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        i = R.id.programRecyclerView;
                                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                        if (recyclerView2 != null) {
                                            i = R.id.startTopicItemButton;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.startTopicItemButtonLockIcon;
                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView2 != null) {
                                                    i = R.id.startTopicItemButtonText;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.titleContainer;
                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout2 != null) {
                                                            i = R.id.titleLabel;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView3 != null) {
                                                                i = R.id.toggleButtonsContainer;
                                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                if (constraintLayout != null) {
                                                                    i = R.id.topicsButton;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.topicsContentScrollView;
                                                                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                                                        if (nestedScrollView != null) {
                                                                            i = R.id.topicsLabel;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView5 != null) {
                                                                                return new ActivityFreeSpeakingBinding((FrameLayout) view, recyclerView, imageButton, viewPager2, findChildViewById, findChildViewById2, nestedScrollableConstraintLayout, imageView, frameLayout, staticViewPager, textView, recyclerView2, linearLayout, imageView2, textView2, linearLayout2, textView3, constraintLayout, textView4, nestedScrollView, textView5);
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
