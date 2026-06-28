package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer;

/* loaded from: classes3.dex */
public final class WordsSingleChoicePracticeItemBinding implements ViewBinding {
    public final NativeSpeakerPlayer nativeSpeakerPlayer;
    public final RecyclerView optionsRecyclerView;
    public final TextView resultTextView;
    private final ConstraintLayout rootView;
    public final TextView taskDescriptionTextView;
    public final View wordBottomLine;
    public final TextView wordTextView;

    private WordsSingleChoicePracticeItemBinding(ConstraintLayout constraintLayout, NativeSpeakerPlayer nativeSpeakerPlayer, RecyclerView recyclerView, TextView textView, TextView textView2, View view, TextView textView3) {
        this.rootView = constraintLayout;
        this.nativeSpeakerPlayer = nativeSpeakerPlayer;
        this.optionsRecyclerView = recyclerView;
        this.resultTextView = textView;
        this.taskDescriptionTextView = textView2;
        this.wordBottomLine = view;
        this.wordTextView = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsSingleChoicePracticeItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsSingleChoicePracticeItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_single_choice_practice_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsSingleChoicePracticeItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.nativeSpeakerPlayer;
        NativeSpeakerPlayer nativeSpeakerPlayer = (NativeSpeakerPlayer) ViewBindings.findChildViewById(view, i);
        if (nativeSpeakerPlayer != null) {
            i = R.id.optionsRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.resultTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.taskDescriptionTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wordBottomLine))) != null) {
                        i = R.id.wordTextView;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            return new WordsSingleChoicePracticeItemBinding((ConstraintLayout) view, nativeSpeakerPlayer, recyclerView, textView, textView2, findChildViewById, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
