package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityChangeLanguageBinding implements ViewBinding {
    public final ConstraintLayout changeInterfaceButton;
    public final TextView changeInterfaceTextView;
    public final ConstraintLayout changeNativeButton;
    public final TextView changeNativeTextView;
    public final ImageButton closeButton;
    public final ImageView interfaceLanguageIcon;
    public final TextView interfaceLanguageName;
    public final TextView interfaceLanguageTitle;
    public final ImageButton nativeLanguageDelete;
    public final ImageView nativeLanguageIcon;
    public final TextView nativeLanguageName;
    public final TextView nativeLanguageTitle;
    private final EdgeToEdgeConstraintLayout rootView;
    public final TextView titleTextView;

    private ActivityChangeLanguageBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, ImageButton imageButton, ImageView imageView, TextView textView3, TextView textView4, ImageButton imageButton2, ImageView imageView2, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.changeInterfaceButton = constraintLayout;
        this.changeInterfaceTextView = textView;
        this.changeNativeButton = constraintLayout2;
        this.changeNativeTextView = textView2;
        this.closeButton = imageButton;
        this.interfaceLanguageIcon = imageView;
        this.interfaceLanguageName = textView3;
        this.interfaceLanguageTitle = textView4;
        this.nativeLanguageDelete = imageButton2;
        this.nativeLanguageIcon = imageView2;
        this.nativeLanguageName = textView5;
        this.nativeLanguageTitle = textView6;
        this.titleTextView = textView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityChangeLanguageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityChangeLanguageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_change_language, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityChangeLanguageBinding bind(View view) {
        int i = R.id.changeInterfaceButton;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.changeInterfaceTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.changeNativeButton;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout2 != null) {
                    i = R.id.changeNativeTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.closeButton;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton != null) {
                            i = R.id.interfaceLanguageIcon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.interfaceLanguageName;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.interfaceLanguageTitle;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView4 != null) {
                                        i = R.id.nativeLanguageDelete;
                                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton2 != null) {
                                            i = R.id.nativeLanguageIcon;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                i = R.id.nativeLanguageName;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.nativeLanguageTitle;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView6 != null) {
                                                        i = R.id.titleTextView;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView7 != null) {
                                                            return new ActivityChangeLanguageBinding((EdgeToEdgeConstraintLayout) view, constraintLayout, textView, constraintLayout2, textView2, imageButton, imageView, textView3, textView4, imageButton2, imageView2, textView5, textView6, textView7);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
