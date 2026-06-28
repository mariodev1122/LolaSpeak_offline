package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class WordsPackViewBinding implements ViewBinding {
    public final ShapeableImageView completedImage;
    public final TextView emojiView;
    public final TextView englishLevelText;
    public final ImageView iconView;
    public final ShapeableImageView inProgressImage;
    public final View lockIcon;
    public final View progressBackgroundView;
    private final ConstraintLayout rootView;
    public final TextView slash;
    public final LinearLayout statsContainer;
    public final TextView titleText;
    public final TextView wordsCountCurrent;
    public final TextView wordsCountTotal;

    private WordsPackViewBinding(ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, TextView textView, TextView textView2, ImageView imageView, ShapeableImageView shapeableImageView2, View view, View view2, TextView textView3, LinearLayout linearLayout, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = constraintLayout;
        this.completedImage = shapeableImageView;
        this.emojiView = textView;
        this.englishLevelText = textView2;
        this.iconView = imageView;
        this.inProgressImage = shapeableImageView2;
        this.lockIcon = view;
        this.progressBackgroundView = view2;
        this.slash = textView3;
        this.statsContainer = linearLayout;
        this.titleText = textView4;
        this.wordsCountCurrent = textView5;
        this.wordsCountTotal = textView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsPackViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsPackViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_pack_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsPackViewBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.completedImage;
        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
        if (shapeableImageView != null) {
            i = R.id.emojiView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.englishLevelText;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.iconView;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.inProgressImage;
                        ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                        if (shapeableImageView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.lockIcon))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.progressBackgroundView))) != null) {
                            i = R.id.slash;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.statsContainer;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.titleText;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView4 != null) {
                                        i = R.id.wordsCountCurrent;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView5 != null) {
                                            i = R.id.wordsCountTotal;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView6 != null) {
                                                return new WordsPackViewBinding((ConstraintLayout) view, shapeableImageView, textView, textView2, imageView, shapeableImageView2, findChildViewById, findChildViewById2, textView3, linearLayout, textView4, textView5, textView6);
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
