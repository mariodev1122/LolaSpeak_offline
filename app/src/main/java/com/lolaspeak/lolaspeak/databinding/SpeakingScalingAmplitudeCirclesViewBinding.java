package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class SpeakingScalingAmplitudeCirclesViewBinding implements ViewBinding {
    private final View rootView;

    private SpeakingScalingAmplitudeCirclesViewBinding(View view) {
        this.rootView = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static SpeakingScalingAmplitudeCirclesViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.speaking_scaling_amplitude_circles_view, viewGroup);
        return bind(viewGroup);
    }

    public static SpeakingScalingAmplitudeCirclesViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new SpeakingScalingAmplitudeCirclesViewBinding(view);
    }
}
