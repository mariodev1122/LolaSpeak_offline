package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.components.WordClickableTextView;

/* loaded from: classes3.dex */
public final class ActivityPronunciationDetailsBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final LinearLayout loader;
    public final ImageButton nextButton;
    public final View nextWordButton;
    public final WordClickableTextView phraseTextView;
    public final View prevWordButton;
    private final ConstraintLayout rootView;
    public final SegmentedProgressBar segmentedProgressBar;
    public final CardView symbolSoundButtonContainer;
    public final ImageButton symbolSoundButtonPlay;
    public final ImageButton symbolSoundButtonStop;
    public final FrameLayout symbolWatchButtonContainer;
    public final ImageView symbolWatchButtonCover;
    public final TextureView symbolWatchTextureView;
    public final RecyclerView symbolsRecyclerView;
    public final ViewPager2 wordsPager;

    private ActivityPronunciationDetailsBinding(ConstraintLayout constraintLayout, ImageButton imageButton, LinearLayout linearLayout, ImageButton imageButton2, View view, WordClickableTextView wordClickableTextView, View view2, SegmentedProgressBar segmentedProgressBar, CardView cardView, ImageButton imageButton3, ImageButton imageButton4, FrameLayout frameLayout, ImageView imageView, TextureView textureView, RecyclerView recyclerView, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.loader = linearLayout;
        this.nextButton = imageButton2;
        this.nextWordButton = view;
        this.phraseTextView = wordClickableTextView;
        this.prevWordButton = view2;
        this.segmentedProgressBar = segmentedProgressBar;
        this.symbolSoundButtonContainer = cardView;
        this.symbolSoundButtonPlay = imageButton3;
        this.symbolSoundButtonStop = imageButton4;
        this.symbolWatchButtonContainer = frameLayout;
        this.symbolWatchButtonCover = imageView;
        this.symbolWatchTextureView = textureView;
        this.symbolsRecyclerView = recyclerView;
        this.wordsPager = viewPager2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityPronunciationDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityPronunciationDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_pronunciation_details, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityPronunciationDetailsBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.loader;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.nextButton;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.nextWordButton))) != null) {
                    i = R.id.phraseTextView;
                    WordClickableTextView wordClickableTextView = (WordClickableTextView) ViewBindings.findChildViewById(view, i);
                    if (wordClickableTextView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.prevWordButton))) != null) {
                        i = R.id.segmentedProgressBar;
                        SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                        if (segmentedProgressBar != null) {
                            i = R.id.symbolSoundButtonContainer;
                            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                            if (cardView != null) {
                                i = R.id.symbolSoundButtonPlay;
                                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton3 != null) {
                                    i = R.id.symbolSoundButtonStop;
                                    ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton4 != null) {
                                        i = R.id.symbolWatchButtonContainer;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout != null) {
                                            i = R.id.symbolWatchButtonCover;
                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView != null) {
                                                i = R.id.symbolWatchTextureView;
                                                TextureView textureView = (TextureView) ViewBindings.findChildViewById(view, i);
                                                if (textureView != null) {
                                                    i = R.id.symbolsRecyclerView;
                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                    if (recyclerView != null) {
                                                        i = R.id.wordsPager;
                                                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                                                        if (viewPager2 != null) {
                                                            return new ActivityPronunciationDetailsBinding((ConstraintLayout) view, imageButton, linearLayout, imageButton2, findChildViewById, wordClickableTextView, findChildViewById2, segmentedProgressBar, cardView, imageButton3, imageButton4, frameLayout, imageView, textureView, recyclerView, viewPager2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
