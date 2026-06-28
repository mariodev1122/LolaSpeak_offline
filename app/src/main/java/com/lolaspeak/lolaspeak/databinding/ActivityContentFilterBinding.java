package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityContentFilterBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final RecyclerView contentFilterRecyclerView;
    private final AlphaGradientConstraintLayout rootView;

    private ActivityContentFilterBinding(AlphaGradientConstraintLayout alphaGradientConstraintLayout, ImageButton imageButton, RecyclerView recyclerView) {
        this.rootView = alphaGradientConstraintLayout;
        this.closeButton = imageButton;
        this.contentFilterRecyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public AlphaGradientConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityContentFilterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityContentFilterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_content_filter, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityContentFilterBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.contentFilterRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                return new ActivityContentFilterBinding((AlphaGradientConstraintLayout) view, imageButton, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
