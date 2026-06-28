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
public final class SuccessSentEmailDialogBinding implements ViewBinding {
    public final ImageButton closeDialog;
    public final TextView emailLabel;
    public final Button openEmail;
    private final LinearLayout rootView;

    private SuccessSentEmailDialogBinding(LinearLayout linearLayout, ImageButton imageButton, TextView textView, Button button) {
        this.rootView = linearLayout;
        this.closeDialog = imageButton;
        this.emailLabel = textView;
        this.openEmail = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SuccessSentEmailDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SuccessSentEmailDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.success_sent_email_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SuccessSentEmailDialogBinding bind(View view) {
        int i = R.id.closeDialog;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.emailLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.openEmail;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    return new SuccessSentEmailDialogBinding((LinearLayout) view, imageButton, textView, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
