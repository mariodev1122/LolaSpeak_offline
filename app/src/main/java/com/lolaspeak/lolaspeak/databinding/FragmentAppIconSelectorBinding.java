package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class FragmentAppIconSelectorBinding implements ViewBinding {
    public final Button applyIconButton;
    public final BottomSheetDragHandleView dragHandle;
    public final RecyclerView iconsRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentAppIconSelectorBinding(ConstraintLayout constraintLayout, Button button, BottomSheetDragHandleView bottomSheetDragHandleView, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.applyIconButton = button;
        this.dragHandle = bottomSheetDragHandleView;
        this.iconsRecyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentAppIconSelectorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAppIconSelectorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_app_icon_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentAppIconSelectorBinding bind(View view) {
        int i = R.id.applyIconButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.dragHandle;
            BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) ViewBindings.findChildViewById(view, i);
            if (bottomSheetDragHandleView != null) {
                i = R.id.iconsRecyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    return new FragmentAppIconSelectorBinding((ConstraintLayout) view, button, bottomSheetDragHandleView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
