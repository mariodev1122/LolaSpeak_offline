package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer;

/* loaded from: classes3.dex */
public final class WordsPuzzlePracticeItemBinding implements ViewBinding {
    public final Button checkButton;
    public final NativeSpeakerPlayer nativeSpeakerPlayer;
    public final WordsTaskResultContainerBinding resultContainer;
    private final ConstraintLayout rootView;
    public final RecyclerView sourceRecyclerView;
    public final RecyclerView targetRecyclerView;
    public final FrameLayout taskContainer;
    public final TextView taskDescriptionTextView;
    public final TextView taskTextView;

    private WordsPuzzlePracticeItemBinding(ConstraintLayout constraintLayout, Button button, NativeSpeakerPlayer nativeSpeakerPlayer, WordsTaskResultContainerBinding wordsTaskResultContainerBinding, RecyclerView recyclerView, RecyclerView recyclerView2, FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.checkButton = button;
        this.nativeSpeakerPlayer = nativeSpeakerPlayer;
        this.resultContainer = wordsTaskResultContainerBinding;
        this.sourceRecyclerView = recyclerView;
        this.targetRecyclerView = recyclerView2;
        this.taskContainer = frameLayout;
        this.taskDescriptionTextView = textView;
        this.taskTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsPuzzlePracticeItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsPuzzlePracticeItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_puzzle_practice_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsPuzzlePracticeItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.checkButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.nativeSpeakerPlayer;
            NativeSpeakerPlayer nativeSpeakerPlayer = (NativeSpeakerPlayer) ViewBindings.findChildViewById(view, i);
            if (nativeSpeakerPlayer != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.resultContainer))) != null) {
                WordsTaskResultContainerBinding bind = WordsTaskResultContainerBinding.bind(findChildViewById);
                i = R.id.sourceRecyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    i = R.id.targetRecyclerView;
                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView2 != null) {
                        i = R.id.taskContainer;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.taskDescriptionTextView;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.taskTextView;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    return new WordsPuzzlePracticeItemBinding((ConstraintLayout) view, button, nativeSpeakerPlayer, bind, recyclerView, recyclerView2, frameLayout, textView, textView2);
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
