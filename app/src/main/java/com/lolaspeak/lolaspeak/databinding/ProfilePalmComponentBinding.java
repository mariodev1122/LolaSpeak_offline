package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class ProfilePalmComponentBinding implements ViewBinding {
    public final LinearLayout contentContainer;
    public final BitmapShaderTextView description;
    public final BitmapShaderTextView label;
    public final ImageView palmLeft;
    public final ImageView palmRight;
    private final ConstraintLayout rootView;

    private ProfilePalmComponentBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, BitmapShaderTextView bitmapShaderTextView, BitmapShaderTextView bitmapShaderTextView2, ImageView imageView, ImageView imageView2) {
        this.rootView = constraintLayout;
        this.contentContainer = linearLayout;
        this.description = bitmapShaderTextView;
        this.label = bitmapShaderTextView2;
        this.palmLeft = imageView;
        this.palmRight = imageView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ProfilePalmComponentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ProfilePalmComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.profile_palm_component, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ProfilePalmComponentBinding bind(View view) {
        int i = R.id.contentContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.description;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                i = R.id.label;
                BitmapShaderTextView bitmapShaderTextView2 = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                if (bitmapShaderTextView2 != null) {
                    i = R.id.palmLeft;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.palmRight;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            return new ProfilePalmComponentBinding((ConstraintLayout) view, linearLayout, bitmapShaderTextView, bitmapShaderTextView2, imageView, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
