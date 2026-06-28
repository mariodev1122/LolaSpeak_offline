package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.WordClickableTextView;

/* loaded from: classes3.dex */
public final class ActivityFavoritesAddBinding implements ViewBinding {
    public final LinearLayout addButton;
    public final ImageButton closeButton;
    public final LinearLayout loader;
    public final View nextWordButton;
    public final WordClickableTextView phraseTextView;
    public final View prevWordButton;
    public final TextView removeButton;
    private final FrameLayout rootView;
    public final ViewPager2 wordsPager;

    private ActivityFavoritesAddBinding(FrameLayout frameLayout, LinearLayout linearLayout, ImageButton imageButton, LinearLayout linearLayout2, View view, WordClickableTextView wordClickableTextView, View view2, TextView textView, ViewPager2 viewPager2) {
        this.rootView = frameLayout;
        this.addButton = linearLayout;
        this.closeButton = imageButton;
        this.loader = linearLayout2;
        this.nextWordButton = view;
        this.phraseTextView = wordClickableTextView;
        this.prevWordButton = view2;
        this.removeButton = textView;
        this.wordsPager = viewPager2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFavoritesAddBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityFavoritesAddBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_favorites_add, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityFavoritesAddBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.addButton;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.loader;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.nextWordButton))) != null) {
                    i = R.id.phraseTextView;
                    WordClickableTextView wordClickableTextView = (WordClickableTextView) ViewBindings.findChildViewById(view, i);
                    if (wordClickableTextView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.prevWordButton))) != null) {
                        i = R.id.removeButton;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.wordsPager;
                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                            if (viewPager2 != null) {
                                return new ActivityFavoritesAddBinding((FrameLayout) view, linearLayout, imageButton, linearLayout2, findChildViewById, wordClickableTextView, findChildViewById2, textView, viewPager2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
