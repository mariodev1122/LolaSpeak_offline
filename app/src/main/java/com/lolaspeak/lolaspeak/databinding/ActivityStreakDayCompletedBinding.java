package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.UsersStreakComponent;

/* loaded from: classes3.dex */
public final class ActivityStreakDayCompletedBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final Button continueButton;
    private final ConstraintLayout rootView;
    public final UsersStreakComponent usersStreakComponent;

    private ActivityStreakDayCompletedBinding(ConstraintLayout constraintLayout, ImageButton imageButton, Button button, UsersStreakComponent usersStreakComponent) {
        this.rootView = constraintLayout;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.usersStreakComponent = usersStreakComponent;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityStreakDayCompletedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityStreakDayCompletedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_streak_day_completed, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityStreakDayCompletedBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.continueButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.usersStreakComponent;
                UsersStreakComponent usersStreakComponent = (UsersStreakComponent) ViewBindings.findChildViewById(view, i);
                if (usersStreakComponent != null) {
                    return new ActivityStreakDayCompletedBinding((ConstraintLayout) view, imageButton, button, usersStreakComponent);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
