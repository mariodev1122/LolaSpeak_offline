package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityLanguagesBinding implements ViewBinding {
    public final EdgeToEdgeConstraintLayout bottomButtonsContainer;
    public final ImageButton closeButton;
    public final Button continueButton;
    public final RecyclerView languageRecyclerView;
    public final AlphaGradientConstraintLayout languagesAlphaGradientContainer;
    public final LinearLayout loader;
    private final ConstraintLayout rootView;
    public final TextView skipTextView;

    private ActivityLanguagesBinding(ConstraintLayout constraintLayout, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, Button button, RecyclerView recyclerView, AlphaGradientConstraintLayout alphaGradientConstraintLayout, LinearLayout linearLayout, TextView textView) {
        this.rootView = constraintLayout;
        this.bottomButtonsContainer = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.languageRecyclerView = recyclerView;
        this.languagesAlphaGradientContainer = alphaGradientConstraintLayout;
        this.loader = linearLayout;
        this.skipTextView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityLanguagesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLanguagesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_languages, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityLanguagesBinding bind(View view) {
        int i = R.id.bottomButtonsContainer;
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (edgeToEdgeConstraintLayout != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.continueButton;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    i = R.id.languageRecyclerView;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.languagesAlphaGradientContainer;
                        AlphaGradientConstraintLayout alphaGradientConstraintLayout = (AlphaGradientConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (alphaGradientConstraintLayout != null) {
                            i = R.id.loader;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.skipTextView;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    return new ActivityLanguagesBinding((ConstraintLayout) view, edgeToEdgeConstraintLayout, imageButton, button, recyclerView, alphaGradientConstraintLayout, linearLayout, textView);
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
