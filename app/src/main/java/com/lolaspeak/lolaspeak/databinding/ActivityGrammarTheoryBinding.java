package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityGrammarTheoryBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final EdgeToEdgeConstraintLayout headerContainer;
    public final ImageButton issueButton;
    public final LinearLayout loader;
    public final Button nextButton;
    private final FrameLayout rootView;
    public final TextView titleTextView;
    public final WebView webView;

    private ActivityGrammarTheoryBinding(FrameLayout frameLayout, ImageButton imageButton, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton2, LinearLayout linearLayout, Button button, TextView textView, WebView webView) {
        this.rootView = frameLayout;
        this.closeButton = imageButton;
        this.headerContainer = edgeToEdgeConstraintLayout;
        this.issueButton = imageButton2;
        this.loader = linearLayout;
        this.nextButton = button;
        this.titleTextView = textView;
        this.webView = webView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityGrammarTheoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGrammarTheoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_grammar_theory, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityGrammarTheoryBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.headerContainer;
            EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (edgeToEdgeConstraintLayout != null) {
                i = R.id.issueButton;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.loader;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.nextButton;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            i = R.id.titleTextView;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.webView;
                                WebView webView = (WebView) ViewBindings.findChildViewById(view, i);
                                if (webView != null) {
                                    return new ActivityGrammarTheoryBinding((FrameLayout) view, imageButton, edgeToEdgeConstraintLayout, imageButton2, linearLayout, button, textView, webView);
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
