package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientBorderView;
import com.lolaspeak.lolaspeak.modules.paywall.components.PaywallOptionsModalItem;

/* loaded from: classes3.dex */
public final class PaywallOptionsModalBinding implements ViewBinding {
    public final FrameLayout bestOfferLabelContainer;
    public final TextView conditionsTextView;
    public final Button continueButton;
    public final BottomSheetDragHandleView dragHandle;
    public final TextView freeTrialTextView;
    public final GradientBorderView longOfferBorderDeselected;
    public final View longOfferBorderSelected;
    public final ConstraintLayout longOfferContainer;
    public final PaywallOptionsModalItem longOfferDetailsContainer;
    public final LinearLayout paywallFooter;
    private final ConstraintLayout rootView;
    public final GradientBorderView shortOfferBorderDeselected;
    public final View shortOfferBorderSelected;
    public final ConstraintLayout shortOfferContainer;
    public final PaywallOptionsModalItem shortOfferDetailsContainer;
    public final TextView termsTextView;
    public final FrameLayout trialLabelContainer;
    public final TextView trialLabelText;

    private PaywallOptionsModalBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, TextView textView, Button button, BottomSheetDragHandleView bottomSheetDragHandleView, TextView textView2, GradientBorderView gradientBorderView, View view, ConstraintLayout constraintLayout2, PaywallOptionsModalItem paywallOptionsModalItem, LinearLayout linearLayout, GradientBorderView gradientBorderView2, View view2, ConstraintLayout constraintLayout3, PaywallOptionsModalItem paywallOptionsModalItem2, TextView textView3, FrameLayout frameLayout2, TextView textView4) {
        this.rootView = constraintLayout;
        this.bestOfferLabelContainer = frameLayout;
        this.conditionsTextView = textView;
        this.continueButton = button;
        this.dragHandle = bottomSheetDragHandleView;
        this.freeTrialTextView = textView2;
        this.longOfferBorderDeselected = gradientBorderView;
        this.longOfferBorderSelected = view;
        this.longOfferContainer = constraintLayout2;
        this.longOfferDetailsContainer = paywallOptionsModalItem;
        this.paywallFooter = linearLayout;
        this.shortOfferBorderDeselected = gradientBorderView2;
        this.shortOfferBorderSelected = view2;
        this.shortOfferContainer = constraintLayout3;
        this.shortOfferDetailsContainer = paywallOptionsModalItem2;
        this.termsTextView = textView3;
        this.trialLabelContainer = frameLayout2;
        this.trialLabelText = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PaywallOptionsModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaywallOptionsModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.paywall_options_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PaywallOptionsModalBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.bestOfferLabelContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.conditionsTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.continueButton;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    i = R.id.dragHandle;
                    BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) ViewBindings.findChildViewById(view, i);
                    if (bottomSheetDragHandleView != null) {
                        i = R.id.freeTrialTextView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.longOfferBorderDeselected;
                            GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                            if (gradientBorderView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.longOfferBorderSelected))) != null) {
                                i = R.id.longOfferContainer;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout != null) {
                                    i = R.id.longOfferDetailsContainer;
                                    PaywallOptionsModalItem paywallOptionsModalItem = (PaywallOptionsModalItem) ViewBindings.findChildViewById(view, i);
                                    if (paywallOptionsModalItem != null) {
                                        i = R.id.paywallFooter;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.shortOfferBorderDeselected;
                                            GradientBorderView gradientBorderView2 = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                                            if (gradientBorderView2 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.shortOfferBorderSelected))) != null) {
                                                i = R.id.shortOfferContainer;
                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                if (constraintLayout2 != null) {
                                                    i = R.id.shortOfferDetailsContainer;
                                                    PaywallOptionsModalItem paywallOptionsModalItem2 = (PaywallOptionsModalItem) ViewBindings.findChildViewById(view, i);
                                                    if (paywallOptionsModalItem2 != null) {
                                                        i = R.id.termsTextView;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            i = R.id.trialLabelContainer;
                                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                            if (frameLayout2 != null) {
                                                                i = R.id.trialLabelText;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView4 != null) {
                                                                    return new PaywallOptionsModalBinding((ConstraintLayout) view, frameLayout, textView, button, bottomSheetDragHandleView, textView2, gradientBorderView, findChildViewById, constraintLayout, paywallOptionsModalItem, linearLayout, gradientBorderView2, findChildViewById2, constraintLayout2, paywallOptionsModalItem2, textView3, frameLayout2, textView4);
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
