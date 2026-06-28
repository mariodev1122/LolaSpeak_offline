package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityFaqListBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final NestedScrollView contentScrollView;
    public final RecyclerView faqRecyclerView;
    public final FrameLayout loader;
    public final EditText questionTextInput;
    public final TextView questionTextInputHeader;
    private final AlphaGradientConstraintLayout rootView;
    public final Button sendButton;
    public final TextView title;

    private ActivityFaqListBinding(AlphaGradientConstraintLayout alphaGradientConstraintLayout, ImageButton imageButton, NestedScrollView nestedScrollView, RecyclerView recyclerView, FrameLayout frameLayout, EditText editText, TextView textView, Button button, TextView textView2) {
        this.rootView = alphaGradientConstraintLayout;
        this.closeButton = imageButton;
        this.contentScrollView = nestedScrollView;
        this.faqRecyclerView = recyclerView;
        this.loader = frameLayout;
        this.questionTextInput = editText;
        this.questionTextInputHeader = textView;
        this.sendButton = button;
        this.title = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public AlphaGradientConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFaqListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityFaqListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_faq_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityFaqListBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.contentScrollView;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
            if (nestedScrollView != null) {
                i = R.id.faqRecyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    i = R.id.loader;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.questionTextInput;
                        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                        if (editText != null) {
                            i = R.id.questionTextInputHeader;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.sendButton;
                                Button button = (Button) ViewBindings.findChildViewById(view, i);
                                if (button != null) {
                                    i = R.id.title;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        return new ActivityFaqListBinding((AlphaGradientConstraintLayout) view, imageButton, nestedScrollView, recyclerView, frameLayout, editText, textView, button, textView2);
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
