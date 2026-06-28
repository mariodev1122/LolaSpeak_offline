package com.lolaspeak.lolaspeak.modules.practice.services;

import rm.com.audiowave.AudioWaveView;

/* loaded from: classes5.dex */
public interface AudioServiceInput {

    public interface Callback {
        void onCompleted();

        void onProgress(int i, int i2);
    }

    void drawWave(AudioWaveView audioWaveView, int i);

    boolean isPlaying();

    void pause();

    void play(int i);

    void seekToPercent(float f);

    void stop();
}
