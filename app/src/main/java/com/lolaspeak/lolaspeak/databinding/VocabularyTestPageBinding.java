package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class VocabularyTestPageBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final RecyclerView wordsPageRecycler;
    public final BitmapShaderTextView wordsPageTitle;

    private VocabularyTestPageBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, BitmapShaderTextView bitmapShaderTextView) {
        this.rootView = constraintLayout;
        this.wordsPageRecycler = recyclerView;
        this.wordsPageTitle = bitmapShaderTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static VocabularyTestPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VocabularyTestPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.vocabulary_test_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static VocabularyTestPageBinding bind(View view) {
        int i = R.id.wordsPageRecycler;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.wordsPageTitle;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                return new VocabularyTestPageBinding((ConstraintLayout) view, recyclerView, bitmapShaderTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
