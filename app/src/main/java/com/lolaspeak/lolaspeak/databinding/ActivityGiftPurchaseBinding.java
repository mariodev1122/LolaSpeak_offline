package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.StaticViewPager;

/* loaded from: classes3.dex */
public final class ActivityGiftPurchaseBinding implements ViewBinding {
    public final GiftPurchaseScreenBinding giftPurchaseScreen;
    public final GiftShareScreenBinding giftShareScreen;
    private final ConstraintLayout rootView;
    public final StaticViewPager viewPager;

    private ActivityGiftPurchaseBinding(ConstraintLayout constraintLayout, GiftPurchaseScreenBinding giftPurchaseScreenBinding, GiftShareScreenBinding giftShareScreenBinding, StaticViewPager staticViewPager) {
        this.rootView = constraintLayout;
        this.giftPurchaseScreen = giftPurchaseScreenBinding;
        this.giftShareScreen = giftShareScreenBinding;
        this.viewPager = staticViewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityGiftPurchaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGiftPurchaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_gift_purchase, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityGiftPurchaseBinding bind(View view) {
        int i = R.id.giftPurchaseScreen;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            GiftPurchaseScreenBinding bind = GiftPurchaseScreenBinding.bind(findChildViewById);
            int i2 = R.id.giftShareScreen;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i2);
            if (findChildViewById2 != null) {
                GiftShareScreenBinding bind2 = GiftShareScreenBinding.bind(findChildViewById2);
                int i3 = R.id.viewPager;
                StaticViewPager staticViewPager = (StaticViewPager) ViewBindings.findChildViewById(view, i3);
                if (staticViewPager != null) {
                    return new ActivityGiftPurchaseBinding((ConstraintLayout) view, bind, bind2, staticViewPager);
                }
                i = i3;
            } else {
                i = i2;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
