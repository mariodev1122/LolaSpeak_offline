package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientBorderView;
import com.lolaspeak.lolaspeak.modules.paywall.components.PaywallTrialOptionsComponentItem;

/* loaded from: classes3.dex */
public final class PaywallTrialOptionsComponentBinding implements ViewBinding {
    public final TextView bestOfferLabel;
    public final ShapeableImageView longOfferBgDeselected;
    public final ShapeableImageView longOfferBgSelected;
    public final GradientBorderView longOfferBorderDeselected;
    public final View longOfferBorderSelected;
    public final ConstraintLayout longOfferButton;
    public final PaywallTrialOptionsComponentItem longOfferDetailsContainer;
    private final View rootView;
    public final ShapeableImageView shortOfferBgDeselected;
    public final ShapeableImageView shortOfferBgSelected;
    public final GradientBorderView shortOfferBorderDeselected;
    public final View shortOfferBorderSelected;
    public final ConstraintLayout shortOfferButton;
    public final PaywallTrialOptionsComponentItem shortOfferDetailsContainer;

    private PaywallTrialOptionsComponentBinding(View view, TextView textView, ShapeableImageView shapeableImageView, ShapeableImageView shapeableImageView2, GradientBorderView gradientBorderView, View view2, ConstraintLayout constraintLayout, PaywallTrialOptionsComponentItem paywallTrialOptionsComponentItem, ShapeableImageView shapeableImageView3, ShapeableImageView shapeableImageView4, GradientBorderView gradientBorderView2, View view3, ConstraintLayout constraintLayout2, PaywallTrialOptionsComponentItem paywallTrialOptionsComponentItem2) {
        this.rootView = view;
        this.bestOfferLabel = textView;
        this.longOfferBgDeselected = shapeableImageView;
        this.longOfferBgSelected = shapeableImageView2;
        this.longOfferBorderDeselected = gradientBorderView;
        this.longOfferBorderSelected = view2;
        this.longOfferButton = constraintLayout;
        this.longOfferDetailsContainer = paywallTrialOptionsComponentItem;
        this.shortOfferBgDeselected = shapeableImageView3;
        this.shortOfferBgSelected = shapeableImageView4;
        this.shortOfferBorderDeselected = gradientBorderView2;
        this.shortOfferBorderSelected = view3;
        this.shortOfferButton = constraintLayout2;
        this.shortOfferDetailsContainer = paywallTrialOptionsComponentItem2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static PaywallTrialOptionsComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.paywall_trial_options_component, viewGroup);
        return bind(viewGroup);
    }

    public static PaywallTrialOptionsComponentBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.bestOfferLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.longOfferBgDeselected;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
            if (shapeableImageView != null) {
                i = R.id.longOfferBgSelected;
                ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                if (shapeableImageView2 != null) {
                    i = R.id.longOfferBorderDeselected;
                    GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                    if (gradientBorderView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.longOfferBorderSelected))) != null) {
                        i = R.id.longOfferButton;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout != null) {
                            i = R.id.longOfferDetailsContainer;
                            PaywallTrialOptionsComponentItem paywallTrialOptionsComponentItem = (PaywallTrialOptionsComponentItem) ViewBindings.findChildViewById(view, i);
                            if (paywallTrialOptionsComponentItem != null) {
                                i = R.id.shortOfferBgDeselected;
                                ShapeableImageView shapeableImageView3 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                                if (shapeableImageView3 != null) {
                                    i = R.id.shortOfferBgSelected;
                                    ShapeableImageView shapeableImageView4 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                                    if (shapeableImageView4 != null) {
                                        i = R.id.shortOfferBorderDeselected;
                                        GradientBorderView gradientBorderView2 = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                                        if (gradientBorderView2 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.shortOfferBorderSelected))) != null) {
                                            i = R.id.shortOfferButton;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                            if (constraintLayout2 != null) {
                                                i = R.id.shortOfferDetailsContainer;
                                                PaywallTrialOptionsComponentItem paywallTrialOptionsComponentItem2 = (PaywallTrialOptionsComponentItem) ViewBindings.findChildViewById(view, i);
                                                if (paywallTrialOptionsComponentItem2 != null) {
                                                    return new PaywallTrialOptionsComponentBinding(view, textView, shapeableImageView, shapeableImageView2, gradientBorderView, findChildViewById, constraintLayout, paywallTrialOptionsComponentItem, shapeableImageView3, shapeableImageView4, gradientBorderView2, findChildViewById2, constraintLayout2, paywallTrialOptionsComponentItem2);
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
