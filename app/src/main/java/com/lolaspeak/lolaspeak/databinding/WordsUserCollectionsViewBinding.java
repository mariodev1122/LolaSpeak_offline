package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NestedScrollableHost;

/* loaded from: classes3.dex */
public final class WordsUserCollectionsViewBinding implements ViewBinding {
    public final ImageButton addCollectionButtonBig;
    public final ImageButton addCollectionButtonSmall;
    public final TextView collectionsText;
    private final ConstraintLayout rootView;
    public final TextView seeAllButton;
    public final RecyclerView userPacksRecyclerView;
    public final NestedScrollableHost userPacksRecyclerViewContainer;

    private WordsUserCollectionsViewBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2, TextView textView, TextView textView2, RecyclerView recyclerView, NestedScrollableHost nestedScrollableHost) {
        this.rootView = constraintLayout;
        this.addCollectionButtonBig = imageButton;
        this.addCollectionButtonSmall = imageButton2;
        this.collectionsText = textView;
        this.seeAllButton = textView2;
        this.userPacksRecyclerView = recyclerView;
        this.userPacksRecyclerViewContainer = nestedScrollableHost;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsUserCollectionsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsUserCollectionsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_user_collections_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsUserCollectionsViewBinding bind(View view) {
        int i = R.id.addCollectionButtonBig;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.addCollectionButtonSmall;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton2 != null) {
                i = R.id.collectionsText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.seeAllButton;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.userPacksRecyclerView;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            i = R.id.userPacksRecyclerViewContainer;
                            NestedScrollableHost nestedScrollableHost = (NestedScrollableHost) ViewBindings.findChildViewById(view, i);
                            if (nestedScrollableHost != null) {
                                return new WordsUserCollectionsViewBinding((ConstraintLayout) view, imageButton, imageButton2, textView, textView2, recyclerView, nestedScrollableHost);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
