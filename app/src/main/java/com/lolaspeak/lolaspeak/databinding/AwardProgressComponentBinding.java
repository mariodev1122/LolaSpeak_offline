package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class AwardProgressComponentBinding implements ViewBinding {
    public final RecyclerView awardProgressRecyclerView;
    public final TextView awardProgressText;
    public final ImageView bottomGradient;
    private final View rootView;

    private AwardProgressComponentBinding(View view, RecyclerView recyclerView, TextView textView, ImageView imageView) {
        this.rootView = view;
        this.awardProgressRecyclerView = recyclerView;
        this.awardProgressText = textView;
        this.bottomGradient = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static AwardProgressComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.award_progress_component, viewGroup);
        return bind(viewGroup);
    }

    public static AwardProgressComponentBinding bind(View view) {
        int i = R.id.awardProgressRecyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.awardProgressText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.bottomGradient;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    return new AwardProgressComponentBinding(view, recyclerView, textView, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
