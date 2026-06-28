package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class FragmentWordsBinding implements ViewBinding {
    public final ImageView brainImage;
    public final TextView invitationTitle;
    public final EdgeToEdgeConstraintLayout loader;
    public final CircularProgressIndicator loaderProgress;
    private final FrameLayout rootView;
    public final Button startVocabularyTestButton;
    public final EdgeToEdgeConstraintLayout vocabularyTestInvitation;
    public final RecyclerView wordsRecyclerView;

    private FragmentWordsBinding(FrameLayout frameLayout, ImageView imageView, TextView textView, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, CircularProgressIndicator circularProgressIndicator, Button button, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout2, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.brainImage = imageView;
        this.invitationTitle = textView;
        this.loader = edgeToEdgeConstraintLayout;
        this.loaderProgress = circularProgressIndicator;
        this.startVocabularyTestButton = button;
        this.vocabularyTestInvitation = edgeToEdgeConstraintLayout2;
        this.wordsRecyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentWordsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentWordsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_words, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentWordsBinding bind(View view) {
        int i = R.id.brainImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.invitationTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.loader;
                EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (edgeToEdgeConstraintLayout != null) {
                    i = R.id.loaderProgress;
                    CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
                    if (circularProgressIndicator != null) {
                        i = R.id.startVocabularyTestButton;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            i = R.id.vocabularyTestInvitation;
                            EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout2 = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (edgeToEdgeConstraintLayout2 != null) {
                                i = R.id.wordsRecyclerView;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                if (recyclerView != null) {
                                    return new FragmentWordsBinding((FrameLayout) view, imageView, textView, edgeToEdgeConstraintLayout, circularProgressIndicator, button, edgeToEdgeConstraintLayout2, recyclerView);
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
