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
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class GrammarTestInvitationBinding implements ViewBinding {
    public final TextView invitationSubtitle;
    public final TextView invitationTitle;
    public final ImageView logoImage;
    private final EdgeToEdgeConstraintLayout rootView;
    public final LinearLayout timeContainer;
    public final TextView timeTextView;

    private GrammarTestInvitationBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, TextView textView, TextView textView2, ImageView imageView, LinearLayout linearLayout, TextView textView3) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.invitationSubtitle = textView;
        this.invitationTitle = textView2;
        this.logoImage = imageView;
        this.timeContainer = linearLayout;
        this.timeTextView = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static GrammarTestInvitationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GrammarTestInvitationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.grammar_test_invitation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GrammarTestInvitationBinding bind(View view) {
        int i = R.id.invitationSubtitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.invitationTitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.logoImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.timeContainer;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.timeTextView;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            return new GrammarTestInvitationBinding((EdgeToEdgeConstraintLayout) view, textView, textView2, imageView, linearLayout, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
