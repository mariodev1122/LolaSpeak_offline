package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class StudyBuddyScalingAmplitudeCirclesViewBinding implements ViewBinding {
    private final View rootView;

    private StudyBuddyScalingAmplitudeCirclesViewBinding(View view) {
        this.rootView = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static StudyBuddyScalingAmplitudeCirclesViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.study_buddy_scaling_amplitude_circles_view, viewGroup);
        return bind(viewGroup);
    }

    public static StudyBuddyScalingAmplitudeCirclesViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new StudyBuddyScalingAmplitudeCirclesViewBinding(view);
    }
}
