package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class WinbackFeedbackScreenBinding implements ViewBinding {
    public final Button nextButton;
    public final EditText reasonTextInput;
    public final NestedScrollView reasonsContainer;
    public final RecyclerView reasonsRecyclerView;
    private final ConstraintLayout rootView;
    public final TextView subTitleLabel;

    private WinbackFeedbackScreenBinding(ConstraintLayout constraintLayout, Button button, EditText editText, NestedScrollView nestedScrollView, RecyclerView recyclerView, TextView textView) {
        this.rootView = constraintLayout;
        this.nextButton = button;
        this.reasonTextInput = editText;
        this.reasonsContainer = nestedScrollView;
        this.reasonsRecyclerView = recyclerView;
        this.subTitleLabel = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WinbackFeedbackScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WinbackFeedbackScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.winback_feedback_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WinbackFeedbackScreenBinding bind(View view) {
        int i = R.id.nextButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.reasonTextInput;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
            if (editText != null) {
                i = R.id.reasonsContainer;
                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                if (nestedScrollView != null) {
                    i = R.id.reasonsRecyclerView;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.subTitleLabel;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new WinbackFeedbackScreenBinding((ConstraintLayout) view, button, editText, nestedScrollView, recyclerView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
