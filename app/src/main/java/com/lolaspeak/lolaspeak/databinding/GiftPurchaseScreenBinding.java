package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.GradientBorderView;

/* loaded from: classes3.dex */
public final class GiftPurchaseScreenBinding implements ViewBinding {
    public final TextView afterPurchaseTextView;
    public final Button continueButton;
    public final ProgressBar continueButtonProgress;
    public final TextView oneTimePurchaseTextView;
    public final LinearLayout oneTimePurchaseView;
    public final ConstraintLayout optionsContainer;
    public final ImageButton purchaseCloseButton;
    private final ConstraintLayout rootView;
    public final TextView subtitleTextView;
    public final ShapeableImageView threeMonthsBgSelected;
    public final GradientBorderView threeMonthsBorderDeselected;
    public final View threeMonthsBorderSelected;
    public final Guideline threeMonthsGuideline;
    public final ImageView threeMonthsLogo;
    public final ConstraintLayout threeMonthsOption;
    public final ConstraintLayout threeMonthsOptionBox;
    public final TextView threeMonthsPeriodText;
    public final TextView threeMonthsPriceText;
    public final View threeMonthsSelectedIcon;
    public final BitmapShaderTextView titleTextView;
    public final ShapeableImageView twelveMonthsBgSelected;
    public final GradientBorderView twelveMonthsBorderDeselected;
    public final View twelveMonthsBorderSelected;
    public final Guideline twelveMonthsGuideline;
    public final ImageView twelveMonthsLogo;
    public final ConstraintLayout twelveMonthsOption;
    public final ConstraintLayout twelveMonthsOptionBox;
    public final TextView twelveMonthsPeriodText;
    public final TextView twelveMonthsPriceText;
    public final View twelveMonthsSelectedIcon;

    private GiftPurchaseScreenBinding(ConstraintLayout constraintLayout, TextView textView, Button button, ProgressBar progressBar, TextView textView2, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ImageButton imageButton, TextView textView3, ShapeableImageView shapeableImageView, GradientBorderView gradientBorderView, View view, Guideline guideline, ImageView imageView, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextView textView4, TextView textView5, View view2, BitmapShaderTextView bitmapShaderTextView, ShapeableImageView shapeableImageView2, GradientBorderView gradientBorderView2, View view3, Guideline guideline2, ImageView imageView2, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, TextView textView6, TextView textView7, View view4) {
        this.rootView = constraintLayout;
        this.afterPurchaseTextView = textView;
        this.continueButton = button;
        this.continueButtonProgress = progressBar;
        this.oneTimePurchaseTextView = textView2;
        this.oneTimePurchaseView = linearLayout;
        this.optionsContainer = constraintLayout2;
        this.purchaseCloseButton = imageButton;
        this.subtitleTextView = textView3;
        this.threeMonthsBgSelected = shapeableImageView;
        this.threeMonthsBorderDeselected = gradientBorderView;
        this.threeMonthsBorderSelected = view;
        this.threeMonthsGuideline = guideline;
        this.threeMonthsLogo = imageView;
        this.threeMonthsOption = constraintLayout3;
        this.threeMonthsOptionBox = constraintLayout4;
        this.threeMonthsPeriodText = textView4;
        this.threeMonthsPriceText = textView5;
        this.threeMonthsSelectedIcon = view2;
        this.titleTextView = bitmapShaderTextView;
        this.twelveMonthsBgSelected = shapeableImageView2;
        this.twelveMonthsBorderDeselected = gradientBorderView2;
        this.twelveMonthsBorderSelected = view3;
        this.twelveMonthsGuideline = guideline2;
        this.twelveMonthsLogo = imageView2;
        this.twelveMonthsOption = constraintLayout5;
        this.twelveMonthsOptionBox = constraintLayout6;
        this.twelveMonthsPeriodText = textView6;
        this.twelveMonthsPriceText = textView7;
        this.twelveMonthsSelectedIcon = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static GiftPurchaseScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GiftPurchaseScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.gift_purchase_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GiftPurchaseScreenBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.afterPurchaseTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.continueButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.continueButtonProgress;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                if (progressBar != null) {
                    i = R.id.oneTimePurchaseTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.oneTimePurchaseView;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.optionsContainer;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                i = R.id.purchaseCloseButton;
                                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton != null) {
                                    i = R.id.subtitleTextView;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.threeMonthsBgSelected;
                                        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                                        if (shapeableImageView != null) {
                                            i = R.id.threeMonthsBorderDeselected;
                                            GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                                            if (gradientBorderView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.threeMonthsBorderSelected))) != null) {
                                                i = R.id.threeMonthsGuideline;
                                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                                if (guideline != null) {
                                                    i = R.id.threeMonthsLogo;
                                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView != null) {
                                                        i = R.id.threeMonthsOption;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                        if (constraintLayout2 != null) {
                                                            i = R.id.threeMonthsOptionBox;
                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                            if (constraintLayout3 != null) {
                                                                i = R.id.threeMonthsPeriodText;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView4 != null) {
                                                                    i = R.id.threeMonthsPriceText;
                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView5 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.threeMonthsSelectedIcon))) != null) {
                                                                        i = R.id.titleTextView;
                                                                        BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                                                                        if (bitmapShaderTextView != null) {
                                                                            i = R.id.twelveMonthsBgSelected;
                                                                            ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                                                                            if (shapeableImageView2 != null) {
                                                                                i = R.id.twelveMonthsBorderDeselected;
                                                                                GradientBorderView gradientBorderView2 = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                                                                                if (gradientBorderView2 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.twelveMonthsBorderSelected))) != null) {
                                                                                    i = R.id.twelveMonthsGuideline;
                                                                                    Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                                                    if (guideline2 != null) {
                                                                                        i = R.id.twelveMonthsLogo;
                                                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                        if (imageView2 != null) {
                                                                                            i = R.id.twelveMonthsOption;
                                                                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (constraintLayout4 != null) {
                                                                                                i = R.id.twelveMonthsOptionBox;
                                                                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (constraintLayout5 != null) {
                                                                                                    i = R.id.twelveMonthsPeriodText;
                                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView6 != null) {
                                                                                                        i = R.id.twelveMonthsPriceText;
                                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView7 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.twelveMonthsSelectedIcon))) != null) {
                                                                                                            return new GiftPurchaseScreenBinding((ConstraintLayout) view, textView, button, progressBar, textView2, linearLayout, constraintLayout, imageButton, textView3, shapeableImageView, gradientBorderView, findChildViewById, guideline, imageView, constraintLayout2, constraintLayout3, textView4, textView5, findChildViewById2, bitmapShaderTextView, shapeableImageView2, gradientBorderView2, findChildViewById3, guideline2, imageView2, constraintLayout4, constraintLayout5, textView6, textView7, findChildViewById4);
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
