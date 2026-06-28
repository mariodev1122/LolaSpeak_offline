package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.PaywallSuccessComponent;

/* loaded from: classes3.dex */
public final class ActivityGiftActivationBinding implements ViewBinding {
    public final Button applyButton;
    public final ProgressBar applyButtonProgress;
    public final ImageButton closeButton;
    public final EditText codeInput;
    private final ConstraintLayout rootView;
    public final PaywallSuccessComponent successScreen;
    public final TextView titleTextView;
    public final ImageView topLineView;

    private ActivityGiftActivationBinding(ConstraintLayout constraintLayout, Button button, ProgressBar progressBar, ImageButton imageButton, EditText editText, PaywallSuccessComponent paywallSuccessComponent, TextView textView, ImageView imageView) {
        this.rootView = constraintLayout;
        this.applyButton = button;
        this.applyButtonProgress = progressBar;
        this.closeButton = imageButton;
        this.codeInput = editText;
        this.successScreen = paywallSuccessComponent;
        this.titleTextView = textView;
        this.topLineView = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityGiftActivationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGiftActivationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_gift_activation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityGiftActivationBinding bind(View view) {
        int i = R.id.applyButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.applyButtonProgress;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
            if (progressBar != null) {
                i = R.id.closeButton;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null) {
                    i = R.id.codeInput;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText != null) {
                        i = R.id.successScreen;
                        PaywallSuccessComponent paywallSuccessComponent = (PaywallSuccessComponent) ViewBindings.findChildViewById(view, i);
                        if (paywallSuccessComponent != null) {
                            i = R.id.titleTextView;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.topLineView;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    return new ActivityGiftActivationBinding((ConstraintLayout) view, button, progressBar, imageButton, editText, paywallSuccessComponent, textView, imageView);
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
