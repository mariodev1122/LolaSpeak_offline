package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class UnitCompletedComponentBinding implements ViewBinding {
    public final ImageView fireImage;
    public final LinearLayout palmContainer;
    public final ImageView palmLeft;
    public final ImageView palmRight;
    private final View rootView;
    public final LinearLayout shareUnitCompletedButton;
    public final TextView unitCompletedCount;
    public final TextView unitCompletedResultText;

    private UnitCompletedComponentBinding(View view, ImageView imageView, LinearLayout linearLayout, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = view;
        this.fireImage = imageView;
        this.palmContainer = linearLayout;
        this.palmLeft = imageView2;
        this.palmRight = imageView3;
        this.shareUnitCompletedButton = linearLayout2;
        this.unitCompletedCount = textView;
        this.unitCompletedResultText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static UnitCompletedComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.unit_completed_component, viewGroup);
        return bind(viewGroup);
    }

    public static UnitCompletedComponentBinding bind(View view) {
        int i = R.id.fireImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.palmContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.palmLeft;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.palmRight;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView3 != null) {
                        i = R.id.shareUnitCompletedButton;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.unitCompletedCount;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.unitCompletedResultText;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    return new UnitCompletedComponentBinding(view, imageView, linearLayout, imageView2, imageView3, linearLayout2, textView, textView2);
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
