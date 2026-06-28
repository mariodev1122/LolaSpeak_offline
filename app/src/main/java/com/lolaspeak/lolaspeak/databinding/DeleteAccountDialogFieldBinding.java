package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputLayout;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class DeleteAccountDialogFieldBinding implements ViewBinding {
    public final TextInputLayout deleteAccountTextInputLayout;
    private final LinearLayout rootView;

    private DeleteAccountDialogFieldBinding(LinearLayout linearLayout, TextInputLayout textInputLayout) {
        this.rootView = linearLayout;
        this.deleteAccountTextInputLayout = textInputLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DeleteAccountDialogFieldBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DeleteAccountDialogFieldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.delete_account_dialog_field, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static DeleteAccountDialogFieldBinding bind(View view) {
        int i = R.id.deleteAccountTextInputLayout;
        TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, i);
        if (textInputLayout != null) {
            return new DeleteAccountDialogFieldBinding((LinearLayout) view, textInputLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
