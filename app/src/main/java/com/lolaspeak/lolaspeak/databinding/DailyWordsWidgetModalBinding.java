package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class DailyWordsWidgetModalBinding implements ViewBinding {
    public final Button addButton;
    public final BottomSheetDragHandleView dragHandle;
    public final ImageView icon;
    public final TextView message;
    private final ConstraintLayout rootView;
    public final DailyWordsWidgetPreviewBinding widgetPreview;

    private DailyWordsWidgetModalBinding(ConstraintLayout constraintLayout, Button button, BottomSheetDragHandleView bottomSheetDragHandleView, ImageView imageView, TextView textView, DailyWordsWidgetPreviewBinding dailyWordsWidgetPreviewBinding) {
        this.rootView = constraintLayout;
        this.addButton = button;
        this.dragHandle = bottomSheetDragHandleView;
        this.icon = imageView;
        this.message = textView;
        this.widgetPreview = dailyWordsWidgetPreviewBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DailyWordsWidgetModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DailyWordsWidgetModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.daily_words_widget_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static DailyWordsWidgetModalBinding bind(View view) {
        View findChildViewById;
        int i = R.id.addButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.dragHandle;
            BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) ViewBindings.findChildViewById(view, i);
            if (bottomSheetDragHandleView != null) {
                i = R.id.icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.message;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.widgetPreview))) != null) {
                        return new DailyWordsWidgetModalBinding((ConstraintLayout) view, button, bottomSheetDragHandleView, imageView, textView, DailyWordsWidgetPreviewBinding.bind(findChildViewById));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
