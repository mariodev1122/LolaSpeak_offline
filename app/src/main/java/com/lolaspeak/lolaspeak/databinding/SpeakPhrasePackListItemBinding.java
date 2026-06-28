package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class SpeakPhrasePackListItemBinding implements ViewBinding {
    public final View completedIcon;
    public final ShapeableImageView coverImage;
    public final View lockedIcon;
    public final View progressBackgroundView;
    public final GradientProgress progressBar;
    private final ConstraintLayout rootView;
    public final TextView titleLabel;

    private SpeakPhrasePackListItemBinding(ConstraintLayout constraintLayout, View view, ShapeableImageView shapeableImageView, View view2, View view3, GradientProgress gradientProgress, TextView textView) {
        this.rootView = constraintLayout;
        this.completedIcon = view;
        this.coverImage = shapeableImageView;
        this.lockedIcon = view2;
        this.progressBackgroundView = view3;
        this.progressBar = gradientProgress;
        this.titleLabel = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SpeakPhrasePackListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SpeakPhrasePackListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.speak_phrase_pack_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SpeakPhrasePackListItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.completedIcon;
        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById3 != null) {
            i = R.id.coverImage;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
            if (shapeableImageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.lockedIcon))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.progressBackgroundView))) != null) {
                i = R.id.progressBar;
                GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                if (gradientProgress != null) {
                    i = R.id.titleLabel;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new SpeakPhrasePackListItemBinding((ConstraintLayout) view, findChildViewById3, shapeableImageView, findChildViewById, findChildViewById2, gradientProgress, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
