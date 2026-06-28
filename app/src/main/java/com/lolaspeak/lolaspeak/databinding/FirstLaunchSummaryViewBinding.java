package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ScalingHeaderView;

/* loaded from: classes3.dex */
public final class FirstLaunchSummaryViewBinding implements ViewBinding {
    public final FirstLaunchSummarySingleItemBinding englishLevelItem;
    public final ScalingHeaderView headerView;
    public final FirstLaunchSummaryListBinding howsContainer;
    public final ImageView languageItemIcon;
    public final TextView languageItemLabel;
    public final FirstLaunchSummarySingleItemBinding practiceGoalItem;
    private final ConstraintLayout rootView;
    public final NestedScrollView scrollView;
    public final FirstLaunchSummaryListBinding strugglesContainer;
    public final FirstLaunchSummaryListBinding topicsContainer;
    public final FirstLaunchSummaryListBinding whysContainer;

    private FirstLaunchSummaryViewBinding(ConstraintLayout constraintLayout, FirstLaunchSummarySingleItemBinding firstLaunchSummarySingleItemBinding, ScalingHeaderView scalingHeaderView, FirstLaunchSummaryListBinding firstLaunchSummaryListBinding, ImageView imageView, TextView textView, FirstLaunchSummarySingleItemBinding firstLaunchSummarySingleItemBinding2, NestedScrollView nestedScrollView, FirstLaunchSummaryListBinding firstLaunchSummaryListBinding2, FirstLaunchSummaryListBinding firstLaunchSummaryListBinding3, FirstLaunchSummaryListBinding firstLaunchSummaryListBinding4) {
        this.rootView = constraintLayout;
        this.englishLevelItem = firstLaunchSummarySingleItemBinding;
        this.headerView = scalingHeaderView;
        this.howsContainer = firstLaunchSummaryListBinding;
        this.languageItemIcon = imageView;
        this.languageItemLabel = textView;
        this.practiceGoalItem = firstLaunchSummarySingleItemBinding2;
        this.scrollView = nestedScrollView;
        this.strugglesContainer = firstLaunchSummaryListBinding2;
        this.topicsContainer = firstLaunchSummaryListBinding3;
        this.whysContainer = firstLaunchSummaryListBinding4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FirstLaunchSummaryViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FirstLaunchSummaryViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.first_launch_summary_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FirstLaunchSummaryViewBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.englishLevelItem;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null) {
            FirstLaunchSummarySingleItemBinding bind = FirstLaunchSummarySingleItemBinding.bind(findChildViewById4);
            i = R.id.headerView;
            ScalingHeaderView scalingHeaderView = (ScalingHeaderView) ViewBindings.findChildViewById(view, i);
            if (scalingHeaderView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.howsContainer))) != null) {
                FirstLaunchSummaryListBinding bind2 = FirstLaunchSummaryListBinding.bind(findChildViewById);
                i = R.id.languageItemIcon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.languageItemLabel;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.practiceGoalItem))) != null) {
                        FirstLaunchSummarySingleItemBinding bind3 = FirstLaunchSummarySingleItemBinding.bind(findChildViewById2);
                        i = R.id.scrollView;
                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                        if (nestedScrollView != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.strugglesContainer))) != null) {
                            FirstLaunchSummaryListBinding bind4 = FirstLaunchSummaryListBinding.bind(findChildViewById3);
                            i = R.id.topicsContainer;
                            View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById5 != null) {
                                FirstLaunchSummaryListBinding bind5 = FirstLaunchSummaryListBinding.bind(findChildViewById5);
                                i = R.id.whysContainer;
                                View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById6 != null) {
                                    return new FirstLaunchSummaryViewBinding((ConstraintLayout) view, bind, scalingHeaderView, bind2, imageView, textView, bind3, nestedScrollView, bind4, bind5, FirstLaunchSummaryListBinding.bind(findChildViewById6));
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
