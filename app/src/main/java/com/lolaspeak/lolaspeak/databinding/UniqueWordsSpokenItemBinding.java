package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class UniqueWordsSpokenItemBinding implements ViewBinding {
    public final TextView itemLabel;
    public final GradientProgress itemProgress;
    public final TextView itemTotal;
    public final TextView itemValue;
    private final ConstraintLayout rootView;
    public final TextView slash;

    private UniqueWordsSpokenItemBinding(ConstraintLayout constraintLayout, TextView textView, GradientProgress gradientProgress, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.itemLabel = textView;
        this.itemProgress = gradientProgress;
        this.itemTotal = textView2;
        this.itemValue = textView3;
        this.slash = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UniqueWordsSpokenItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UniqueWordsSpokenItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.unique_words_spoken_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UniqueWordsSpokenItemBinding bind(View view) {
        int i = R.id.itemLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.itemProgress;
            GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
            if (gradientProgress != null) {
                i = R.id.itemTotal;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.itemValue;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.slash;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            return new UniqueWordsSpokenItemBinding((ConstraintLayout) view, textView, gradientProgress, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
