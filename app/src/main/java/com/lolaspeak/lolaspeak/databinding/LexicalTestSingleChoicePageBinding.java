package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class LexicalTestSingleChoicePageBinding implements ViewBinding {
    public final RecyclerView optionsRecycler;
    private final ConstraintLayout rootView;
    public final ImageView singleLargeImage;
    public final ImageView singleSmallImage;
    public final TextView singleText;
    public final TextView taskText;
    public final ConstraintLayout wordByImagesContainer;
    public final ImageView wordByImagesFirstImage;
    public final View wordByImagesPlus;
    public final ImageView wordByImagesSecondImage;

    private LexicalTestSingleChoicePageBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, ImageView imageView3, View view, ImageView imageView4) {
        this.rootView = constraintLayout;
        this.optionsRecycler = recyclerView;
        this.singleLargeImage = imageView;
        this.singleSmallImage = imageView2;
        this.singleText = textView;
        this.taskText = textView2;
        this.wordByImagesContainer = constraintLayout2;
        this.wordByImagesFirstImage = imageView3;
        this.wordByImagesPlus = view;
        this.wordByImagesSecondImage = imageView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LexicalTestSingleChoicePageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LexicalTestSingleChoicePageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.lexical_test_single_choice_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static LexicalTestSingleChoicePageBinding bind(View view) {
        View findChildViewById;
        int i = R.id.optionsRecycler;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.singleLargeImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.singleSmallImage;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.singleText;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.taskText;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.wordByImagesContainer;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                i = R.id.wordByImagesFirstImage;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wordByImagesPlus))) != null) {
                                    i = R.id.wordByImagesSecondImage;
                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView4 != null) {
                                        return new LexicalTestSingleChoicePageBinding((ConstraintLayout) view, recyclerView, imageView, imageView2, textView, textView2, constraintLayout, imageView3, findChildViewById, imageView4);
                                    }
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
