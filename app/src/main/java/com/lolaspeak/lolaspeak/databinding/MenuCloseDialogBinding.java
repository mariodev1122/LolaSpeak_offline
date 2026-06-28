package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class MenuCloseDialogBinding implements ViewBinding {
    public final TextView buttonDismiss;
    public final ImageButton dismissCloseMenuButton;
    public final Button leavingEpisode;
    private final LinearLayout rootView;

    private MenuCloseDialogBinding(LinearLayout linearLayout, TextView textView, ImageButton imageButton, Button button) {
        this.rootView = linearLayout;
        this.buttonDismiss = textView;
        this.dismissCloseMenuButton = imageButton;
        this.leavingEpisode = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static MenuCloseDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MenuCloseDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.menu_close_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static MenuCloseDialogBinding bind(View view) {
        int i = R.id.buttonDismiss;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.dismissCloseMenuButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.leavingEpisode;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    return new MenuCloseDialogBinding((LinearLayout) view, textView, imageButton, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
