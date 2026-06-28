package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class SpeakCourseListItemBinding implements ViewBinding {
    public final View completedIcon;
    public final FrameLayout oscarContainer;
    public final ImageView poster;
    public final CardView posterContainer;
    public final View progressBackgroundView;
    public final GradientProgress progressBar;
    public final TextView progressLabel;
    private final ConstraintLayout rootView;
    public final ImageView titleImage;

    private SpeakCourseListItemBinding(ConstraintLayout constraintLayout, View view, FrameLayout frameLayout, ImageView imageView, CardView cardView, View view2, GradientProgress gradientProgress, TextView textView, ImageView imageView2) {
        this.rootView = constraintLayout;
        this.completedIcon = view;
        this.oscarContainer = frameLayout;
        this.poster = imageView;
        this.posterContainer = cardView;
        this.progressBackgroundView = view2;
        this.progressBar = gradientProgress;
        this.progressLabel = textView;
        this.titleImage = imageView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SpeakCourseListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SpeakCourseListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.speak_course_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SpeakCourseListItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.completedIcon;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            i = R.id.oscarContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.poster;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.posterContainer;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                    if (cardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.progressBackgroundView))) != null) {
                        i = R.id.progressBar;
                        GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                        if (gradientProgress != null) {
                            i = R.id.progressLabel;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.titleImage;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView2 != null) {
                                    return new SpeakCourseListItemBinding((ConstraintLayout) view, findChildViewById2, frameLayout, imageView, cardView, findChildViewById, gradientProgress, textView, imageView2);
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
