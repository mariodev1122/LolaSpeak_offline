package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.profile.components.UniqueWordsSpokenItem;

/* loaded from: classes3.dex */
public final class UniqueWordsSpokenComponentBinding implements ViewBinding {
    public final UniqueWordsSpokenItem advancedVocabularyItem;
    public final UniqueWordsSpokenItem idiomsItem;
    public final UniqueWordsSpokenItem phrasalVerbsItem;
    private final LinearLayout rootView;
    public final UniqueWordsSpokenItem slangItem;

    private UniqueWordsSpokenComponentBinding(LinearLayout linearLayout, UniqueWordsSpokenItem uniqueWordsSpokenItem, UniqueWordsSpokenItem uniqueWordsSpokenItem2, UniqueWordsSpokenItem uniqueWordsSpokenItem3, UniqueWordsSpokenItem uniqueWordsSpokenItem4) {
        this.rootView = linearLayout;
        this.advancedVocabularyItem = uniqueWordsSpokenItem;
        this.idiomsItem = uniqueWordsSpokenItem2;
        this.phrasalVerbsItem = uniqueWordsSpokenItem3;
        this.slangItem = uniqueWordsSpokenItem4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UniqueWordsSpokenComponentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UniqueWordsSpokenComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.unique_words_spoken_component, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UniqueWordsSpokenComponentBinding bind(View view) {
        int i = R.id.advancedVocabularyItem;
        UniqueWordsSpokenItem uniqueWordsSpokenItem = (UniqueWordsSpokenItem) ViewBindings.findChildViewById(view, i);
        if (uniqueWordsSpokenItem != null) {
            i = R.id.idiomsItem;
            UniqueWordsSpokenItem uniqueWordsSpokenItem2 = (UniqueWordsSpokenItem) ViewBindings.findChildViewById(view, i);
            if (uniqueWordsSpokenItem2 != null) {
                i = R.id.phrasalVerbsItem;
                UniqueWordsSpokenItem uniqueWordsSpokenItem3 = (UniqueWordsSpokenItem) ViewBindings.findChildViewById(view, i);
                if (uniqueWordsSpokenItem3 != null) {
                    i = R.id.slangItem;
                    UniqueWordsSpokenItem uniqueWordsSpokenItem4 = (UniqueWordsSpokenItem) ViewBindings.findChildViewById(view, i);
                    if (uniqueWordsSpokenItem4 != null) {
                        return new UniqueWordsSpokenComponentBinding((LinearLayout) view, uniqueWordsSpokenItem, uniqueWordsSpokenItem2, uniqueWordsSpokenItem3, uniqueWordsSpokenItem4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
