package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityJourneySectionsListBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final LinearLayout loader;
    private final ConstraintLayout rootView;
    public final RecyclerView sectionsRecyclerView;
    public final AlphaGradientConstraintLayout sectionsRecyclerViewContainer;
    public final TextView titleTextView;

    private ActivityJourneySectionsListBinding(ConstraintLayout constraintLayout, ImageButton imageButton, LinearLayout linearLayout, RecyclerView recyclerView, AlphaGradientConstraintLayout alphaGradientConstraintLayout, TextView textView) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.loader = linearLayout;
        this.sectionsRecyclerView = recyclerView;
        this.sectionsRecyclerViewContainer = alphaGradientConstraintLayout;
        this.titleTextView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityJourneySectionsListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityJourneySectionsListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_journey_sections_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityJourneySectionsListBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.loader;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.sectionsRecyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    i = R.id.sectionsRecyclerViewContainer;
                    AlphaGradientConstraintLayout alphaGradientConstraintLayout = (AlphaGradientConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (alphaGradientConstraintLayout != null) {
                        i = R.id.titleTextView;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new ActivityJourneySectionsListBinding((ConstraintLayout) view, imageButton, linearLayout, recyclerView, alphaGradientConstraintLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
