package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class IntonationPlayerBinding implements ViewBinding {
    public final ImageView intonationImage;
    public final ImageView intonationImageProgress;
    public final ImageButton playButton;
    public final View progressIndicatorView;
    private final View rootView;

    private IntonationPlayerBinding(View view, ImageView imageView, ImageView imageView2, ImageButton imageButton, View view2) {
        this.rootView = view;
        this.intonationImage = imageView;
        this.intonationImageProgress = imageView2;
        this.playButton = imageButton;
        this.progressIndicatorView = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static IntonationPlayerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.intonation_player, viewGroup);
        return bind(viewGroup);
    }

    public static IntonationPlayerBinding bind(View view) {
        View findChildViewById;
        int i = R.id.intonationImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.intonationImageProgress;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.playButton;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.progressIndicatorView))) != null) {
                    return new IntonationPlayerBinding(view, imageView, imageView2, imageButton, findChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
