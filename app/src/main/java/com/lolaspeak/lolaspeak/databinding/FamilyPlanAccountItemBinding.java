package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.aitsuki.swipe.SwipeLayout;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class FamilyPlanAccountItemBinding implements ViewBinding {
    public final TextView accountEmail;
    public final TextView accountStatus;
    public final ImageView bottomLineView;
    public final ImageView buttonDelete;
    public final ImageView chevronIcon;
    public final ConstraintLayout itemContainer;
    private final SwipeLayout rootView;
    public final ImageView topLineView;

    private FamilyPlanAccountItemBinding(SwipeLayout swipeLayout, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, ImageView imageView4) {
        this.rootView = swipeLayout;
        this.accountEmail = textView;
        this.accountStatus = textView2;
        this.bottomLineView = imageView;
        this.buttonDelete = imageView2;
        this.chevronIcon = imageView3;
        this.itemContainer = constraintLayout;
        this.topLineView = imageView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public SwipeLayout getRoot() {
        return this.rootView;
    }

    public static FamilyPlanAccountItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FamilyPlanAccountItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.family_plan_account_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FamilyPlanAccountItemBinding bind(View view) {
        int i = R.id.accountEmail;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.accountStatus;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.bottomLineView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.buttonDelete;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.chevronIcon;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView3 != null) {
                            i = R.id.itemContainer;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                i = R.id.topLineView;
                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView4 != null) {
                                    return new FamilyPlanAccountItemBinding((SwipeLayout) view, textView, textView2, imageView, imageView2, imageView3, constraintLayout, imageView4);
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
