package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class WordsToLearnNoMoreWordsModalBinding implements ViewBinding {
    public final ImageView bookIcon;
    public final TextView congratsSubtitleBottom;
    public final TextView congratsSubtitleTop;
    public final TextView congratsText;
    public final Button continueButton;
    private final EdgeToEdgeConstraintLayout rootView;

    private WordsToLearnNoMoreWordsModalBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, Button button) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.bookIcon = imageView;
        this.congratsSubtitleBottom = textView;
        this.congratsSubtitleTop = textView2;
        this.congratsText = textView3;
        this.continueButton = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsToLearnNoMoreWordsModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsToLearnNoMoreWordsModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_to_learn_no_more_words_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsToLearnNoMoreWordsModalBinding bind(View view) {
        int i = R.id.bookIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.congratsSubtitleBottom;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.congratsSubtitleTop;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.congratsText;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.continueButton;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            return new WordsToLearnNoMoreWordsModalBinding((EdgeToEdgeConstraintLayout) view, imageView, textView, textView2, textView3, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
