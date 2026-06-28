package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class SettingCellButtonBinding implements ViewBinding {
    public final BitmapShaderTextView buttonLabelGradient;
    public final TextView buttonLabelWhite;
    public final ImageView chevron;
    private final LinearLayout rootView;
    public final ImageView topLine;

    private SettingCellButtonBinding(LinearLayout linearLayout, BitmapShaderTextView bitmapShaderTextView, TextView textView, ImageView imageView, ImageView imageView2) {
        this.rootView = linearLayout;
        this.buttonLabelGradient = bitmapShaderTextView;
        this.buttonLabelWhite = textView;
        this.chevron = imageView;
        this.topLine = imageView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SettingCellButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SettingCellButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.setting_cell_button, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SettingCellButtonBinding bind(View view) {
        int i = R.id.buttonLabelGradient;
        BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
        if (bitmapShaderTextView != null) {
            i = R.id.buttonLabelWhite;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.chevron;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.topLine;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        return new SettingCellButtonBinding((LinearLayout) view, bitmapShaderTextView, textView, imageView, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
