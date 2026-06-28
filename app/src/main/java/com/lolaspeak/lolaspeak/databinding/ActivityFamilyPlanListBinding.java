package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.aitsuki.swipe.SwipeMenuRecyclerView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ActivityFamilyPlanListBinding implements ViewBinding {
    public final SwipeMenuRecyclerView accountsDataRecyclerView;
    public final RecyclerView accountsIconRecyclerView;
    public final TextView accountsUsageText;
    public final Button addButton;
    public final ImageButton backButton;
    public final FrameLayout loader;
    private final ConstraintLayout rootView;
    public final TextView titleLabel;

    private ActivityFamilyPlanListBinding(ConstraintLayout constraintLayout, SwipeMenuRecyclerView swipeMenuRecyclerView, RecyclerView recyclerView, TextView textView, Button button, ImageButton imageButton, FrameLayout frameLayout, TextView textView2) {
        this.rootView = constraintLayout;
        this.accountsDataRecyclerView = swipeMenuRecyclerView;
        this.accountsIconRecyclerView = recyclerView;
        this.accountsUsageText = textView;
        this.addButton = button;
        this.backButton = imageButton;
        this.loader = frameLayout;
        this.titleLabel = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFamilyPlanListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityFamilyPlanListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_family_plan_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityFamilyPlanListBinding bind(View view) {
        int i = R.id.accountsDataRecyclerView;
        SwipeMenuRecyclerView swipeMenuRecyclerView = (SwipeMenuRecyclerView) ViewBindings.findChildViewById(view, i);
        if (swipeMenuRecyclerView != null) {
            i = R.id.accountsIconRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.accountsUsageText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.addButton;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.backButton;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton != null) {
                            i = R.id.loader;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.titleLabel;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    return new ActivityFamilyPlanListBinding((ConstraintLayout) view, swipeMenuRecyclerView, recyclerView, textView, button, imageButton, frameLayout, textView2);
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
