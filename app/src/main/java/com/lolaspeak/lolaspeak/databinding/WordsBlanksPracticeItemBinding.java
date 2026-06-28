package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class WordsBlanksPracticeItemBinding implements ViewBinding {
    public final RecyclerView optionsRecyclerView;
    public final WordsTaskResultContainerBinding resultContainer;
    private final ConstraintLayout rootView;
    public final FrameLayout sentenceContainer;
    public final RecyclerView sentenceRecyclerView;
    public final TextView taskDescriptionTextView;

    private WordsBlanksPracticeItemBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, WordsTaskResultContainerBinding wordsTaskResultContainerBinding, FrameLayout frameLayout, RecyclerView recyclerView2, TextView textView) {
        this.rootView = constraintLayout;
        this.optionsRecyclerView = recyclerView;
        this.resultContainer = wordsTaskResultContainerBinding;
        this.sentenceContainer = frameLayout;
        this.sentenceRecyclerView = recyclerView2;
        this.taskDescriptionTextView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsBlanksPracticeItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsBlanksPracticeItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_blanks_practice_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsBlanksPracticeItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.optionsRecyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.resultContainer))) != null) {
            WordsTaskResultContainerBinding bind = WordsTaskResultContainerBinding.bind(findChildViewById);
            i = R.id.sentenceContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.sentenceRecyclerView;
                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView2 != null) {
                    i = R.id.taskDescriptionTextView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new WordsBlanksPracticeItemBinding((ConstraintLayout) view, recyclerView, bind, frameLayout, recyclerView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
