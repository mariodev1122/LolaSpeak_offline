package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class PracticeModeChooserComponentBinding implements ViewBinding {
    public final ImageView bottomLineView;
    public final LinearLayout listenContainer;
    public final ImageView listenIcon;
    public final TextView listenLabel;
    public final RadioButton listenToggle;
    public final LinearLayout readContainer;
    public final ImageView readIcon;
    public final TextView readLabel;
    public final RadioButton readToggle;
    public final LinearLayout rememberContainer;
    public final ImageView rememberIcon;
    public final TextView rememberLabel;
    public final RadioButton rememberToggle;
    private final ConstraintLayout rootView;
    public final ConstraintLayout switchContainer;
    public final LinearLayout switchModal;
    public final SwitchCompat switchShuffle;
    public final TextView titleLabel;

    private PracticeModeChooserComponentBinding(ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, ImageView imageView2, TextView textView, RadioButton radioButton, LinearLayout linearLayout2, ImageView imageView3, TextView textView2, RadioButton radioButton2, LinearLayout linearLayout3, ImageView imageView4, TextView textView3, RadioButton radioButton3, ConstraintLayout constraintLayout2, LinearLayout linearLayout4, SwitchCompat switchCompat, TextView textView4) {
        this.rootView = constraintLayout;
        this.bottomLineView = imageView;
        this.listenContainer = linearLayout;
        this.listenIcon = imageView2;
        this.listenLabel = textView;
        this.listenToggle = radioButton;
        this.readContainer = linearLayout2;
        this.readIcon = imageView3;
        this.readLabel = textView2;
        this.readToggle = radioButton2;
        this.rememberContainer = linearLayout3;
        this.rememberIcon = imageView4;
        this.rememberLabel = textView3;
        this.rememberToggle = radioButton3;
        this.switchContainer = constraintLayout2;
        this.switchModal = linearLayout4;
        this.switchShuffle = switchCompat;
        this.titleLabel = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PracticeModeChooserComponentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PracticeModeChooserComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.practice_mode_chooser_component, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PracticeModeChooserComponentBinding bind(View view) {
        int i = R.id.bottomLineView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.listenContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.listenIcon;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.listenLabel;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.listenToggle;
                        RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
                        if (radioButton != null) {
                            i = R.id.readContainer;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.readIcon;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null) {
                                    i = R.id.readLabel;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.readToggle;
                                        RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                        if (radioButton2 != null) {
                                            i = R.id.rememberContainer;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.rememberIcon;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView4 != null) {
                                                    i = R.id.rememberLabel;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView3 != null) {
                                                        i = R.id.rememberToggle;
                                                        RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                        if (radioButton3 != null) {
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                            i = R.id.switchModal;
                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                            if (linearLayout4 != null) {
                                                                i = R.id.switchShuffle;
                                                                SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(view, i);
                                                                if (switchCompat != null) {
                                                                    i = R.id.titleLabel;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null) {
                                                                        return new PracticeModeChooserComponentBinding(constraintLayout, imageView, linearLayout, imageView2, textView, radioButton, linearLayout2, imageView3, textView2, radioButton2, linearLayout3, imageView4, textView3, radioButton3, constraintLayout, linearLayout4, switchCompat, textView4);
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
