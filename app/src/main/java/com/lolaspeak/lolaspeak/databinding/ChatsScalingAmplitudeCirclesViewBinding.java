package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ChatsScalingAmplitudeCirclesViewBinding implements ViewBinding {
    private final View rootView;

    private ChatsScalingAmplitudeCirclesViewBinding(View view) {
        this.rootView = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static ChatsScalingAmplitudeCirclesViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.chats_scaling_amplitude_circles_view, viewGroup);
        return bind(viewGroup);
    }

    public static ChatsScalingAmplitudeCirclesViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new ChatsScalingAmplitudeCirclesViewBinding(view);
    }
}
