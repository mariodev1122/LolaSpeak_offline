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

/* loaded from: classes3.dex */
public final class FreeSpeakingSpeakListItemBinding implements ViewBinding {
    public final View completedIcon;
    public final ShapeableImageView coverImage;
    public final View lockedIcon;
    private final ConstraintLayout rootView;
    public final TextView titleLabel;

    private FreeSpeakingSpeakListItemBinding(ConstraintLayout constraintLayout, View view, ShapeableImageView shapeableImageView, View view2, TextView textView) {
        this.rootView = constraintLayout;
        this.completedIcon = view;
        this.coverImage = shapeableImageView;
        this.lockedIcon = view2;
        this.titleLabel = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FreeSpeakingSpeakListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FreeSpeakingSpeakListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.free_speaking_speak_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FreeSpeakingSpeakListItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.completedIcon;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            i = R.id.coverImage;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
            if (shapeableImageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.lockedIcon))) != null) {
                i = R.id.titleLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new FreeSpeakingSpeakListItemBinding((ConstraintLayout) view, findChildViewById2, shapeableImageView, findChildViewById, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
