package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.contentfilter.components.ContentFilterComponent;

/* loaded from: classes3.dex */
public final class SpeakListHeaderBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final ContentFilterComponent contentFilterComponent;
    public final ImageView iconImage;
    private final ConstraintLayout rootView;
    public final LinearLayout titleContainer;
    public final TextView titleLabel;

    private SpeakListHeaderBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ContentFilterComponent contentFilterComponent, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.contentFilterComponent = contentFilterComponent;
        this.iconImage = imageView;
        this.titleContainer = linearLayout;
        this.titleLabel = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SpeakListHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SpeakListHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.speak_list_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SpeakListHeaderBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.contentFilterComponent;
            ContentFilterComponent contentFilterComponent = (ContentFilterComponent) ViewBindings.findChildViewById(view, i);
            if (contentFilterComponent != null) {
                i = R.id.iconImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.titleContainer;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.titleLabel;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new SpeakListHeaderBinding((ConstraintLayout) view, imageButton, contentFilterComponent, imageView, linearLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
