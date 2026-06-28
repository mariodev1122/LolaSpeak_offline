package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.aitsuki.swipe.SwipeLayout;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class WordsListRecyclerItemBinding implements ViewBinding {
    public final ImageView bottomLineView;
    public final ImageView buttonDelete;
    public final ImageButton buttonPlay;
    public final ImageButton buttonStop;
    public final FrameLayout buttonsContainer;
    public final ConstraintLayout itemContainer;
    public final ImageView newIcon;
    public final ImageView progressIcon;
    private final SwipeLayout rootView;
    public final TextView textView;
    public final ImageView topLineView;
    public final TextView translationView;

    private WordsListRecyclerItemBinding(SwipeLayout swipeLayout, ImageView imageView, ImageView imageView2, ImageButton imageButton, ImageButton imageButton2, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView3, ImageView imageView4, TextView textView, ImageView imageView5, TextView textView2) {
        this.rootView = swipeLayout;
        this.bottomLineView = imageView;
        this.buttonDelete = imageView2;
        this.buttonPlay = imageButton;
        this.buttonStop = imageButton2;
        this.buttonsContainer = frameLayout;
        this.itemContainer = constraintLayout;
        this.newIcon = imageView3;
        this.progressIcon = imageView4;
        this.textView = textView;
        this.topLineView = imageView5;
        this.translationView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public SwipeLayout getRoot() {
        return this.rootView;
    }

    public static WordsListRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsListRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_list_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsListRecyclerItemBinding bind(View view) {
        int i = R.id.bottomLineView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.buttonDelete;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.buttonPlay;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null) {
                    i = R.id.buttonStop;
                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton2 != null) {
                        i = R.id.buttonsContainer;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.itemContainer;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                i = R.id.newIcon;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null) {
                                    i = R.id.progressIcon;
                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView4 != null) {
                                        i = R.id.textView;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.topLineView;
                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView5 != null) {
                                                i = R.id.translationView;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView2 != null) {
                                                    return new WordsListRecyclerItemBinding((SwipeLayout) view, imageView, imageView2, imageButton, imageButton2, frameLayout, constraintLayout, imageView3, imageView4, textView, imageView5, textView2);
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
