package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityFaqItemBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final NestedScrollView contentScrollView;
    public final TextView descriptionTextView;
    private final AlphaGradientConstraintLayout rootView;
    public final TextView titleTextView;

    private ActivityFaqItemBinding(AlphaGradientConstraintLayout alphaGradientConstraintLayout, ImageButton imageButton, NestedScrollView nestedScrollView, TextView textView, TextView textView2) {
        this.rootView = alphaGradientConstraintLayout;
        this.closeButton = imageButton;
        this.contentScrollView = nestedScrollView;
        this.descriptionTextView = textView;
        this.titleTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public AlphaGradientConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFaqItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityFaqItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_faq_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityFaqItemBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.contentScrollView;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
            if (nestedScrollView != null) {
                i = R.id.descriptionTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.titleTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new ActivityFaqItemBinding((AlphaGradientConstraintLayout) view, imageButton, nestedScrollView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
