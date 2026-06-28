package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import rm.com.audiowave.AudioWaveView;

/* loaded from: classes3.dex */
public final class NativeSpeakerPlayerBinding implements ViewBinding {
    public final ImageButton normalPlaybackButtonPlay;
    public final ImageButton normalPlaybackButtonStop;
    private final ConstraintLayout rootView;
    public final ImageButton slowPlaybackButtonPlay;
    public final ImageButton slowPlaybackButtonStop;
    public final AudioWaveView waveView;

    private NativeSpeakerPlayerBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, AudioWaveView audioWaveView) {
        this.rootView = constraintLayout;
        this.normalPlaybackButtonPlay = imageButton;
        this.normalPlaybackButtonStop = imageButton2;
        this.slowPlaybackButtonPlay = imageButton3;
        this.slowPlaybackButtonStop = imageButton4;
        this.waveView = audioWaveView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static NativeSpeakerPlayerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NativeSpeakerPlayerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.native_speaker_player, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NativeSpeakerPlayerBinding bind(View view) {
        int i = R.id.normalPlaybackButtonPlay;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.normalPlaybackButtonStop;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton2 != null) {
                i = R.id.slowPlaybackButtonPlay;
                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton3 != null) {
                    i = R.id.slowPlaybackButtonStop;
                    ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton4 != null) {
                        i = R.id.waveView;
                        AudioWaveView audioWaveView = (AudioWaveView) ViewBindings.findChildViewById(view, i);
                        if (audioWaveView != null) {
                            return new NativeSpeakerPlayerBinding((ConstraintLayout) view, imageButton, imageButton2, imageButton3, imageButton4, audioWaveView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
