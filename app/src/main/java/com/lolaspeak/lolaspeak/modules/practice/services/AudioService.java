package com.lolaspeak.lolaspeak.modules.practice.services;

import android.animation.Animator;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput;
import com.lolaspeak.lolaspeak.networking.SimpleFileDownloader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import rm.com.audiowave.AudioWaveView;

/* loaded from: classes5.dex */
public class AudioService implements AudioServiceInput {
    private Runnable audioProgressUpdateRunnable;
    private final AudioServiceInput.Callback callback;
    private MediaPlayer mediaPlayer;
    private final LottieAnimationView playInTitle;
    private final Map<Integer, byte[]> tracks = new HashMap();
    private final String TAG = "AudioService";
    private final Handler audioProgressUpdateHandler = new Handler(Looper.getMainLooper());

    public AudioService(final Map<Integer, String> map, final LottieAnimationView lottieAnimationView, final AudioServiceInput.Callback callback) {
        this.callback = callback;
        this.playInTitle = lottieAnimationView;
        lottieAnimationView.setAnimation("playback_static.json");
        lottieAnimationView.setRepeatMode(1);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
        lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.services.AudioService.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (AudioService.this.mediaPlayer == null || AudioService.this.mediaPlayer.isPlaying()) {
                    return;
                }
                lottieAnimationView.setAnimation("playback_static.json");
                lottieAnimationView.playAnimation();
            }
        });
        this.audioProgressUpdateRunnable = new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.services.AudioService$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AudioService.this.m1158x3a74a489(callback);
            }
        };
        for (final Integer num : map.keySet()) {
            new Thread(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.services.AudioService$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    AudioService.this.m1159xb8d5a868(map, num);
                }
            }).start();
        }
    }

    /* renamed from: lambda$new$0$com-lolaspeak-lolaspeak-modules-practice-services-AudioService, reason: not valid java name */
    /* synthetic */ void m1158x3a74a489(AudioServiceInput.Callback callback) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            callback.onProgress(mediaPlayer.getCurrentPosition(), this.mediaPlayer.getDuration());
        }
        this.audioProgressUpdateHandler.postDelayed(this.audioProgressUpdateRunnable, 40L);
    }

    /* renamed from: lambda$new$1$com-lolaspeak-lolaspeak-modules-practice-services-AudioService, reason: not valid java name */
    /* synthetic */ void m1159xb8d5a868(Map map, Integer num) {
        try {
            this.tracks.put(num, SimpleFileDownloader.getBytesFromUrl((String) map.get(num)));
        } catch (Exception unused) {
        }
    }

    private void prepareAudio(byte[] bArr) {
        try {
            File createTempFile = File.createTempFile("segment", "mp3");
            createTempFile.deleteOnExit();
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.mediaPlayer = mediaPlayer;
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.services.AudioService$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    AudioService.this.m1160xa96b67de(mediaPlayer2);
                }
            });
            this.mediaPlayer.setDataSource(createTempFile.getAbsolutePath());
            this.mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
            this.mediaPlayer.prepare();
        } catch (IOException unused) {
        }
    }

    /* renamed from: lambda$prepareAudio$2$com-lolaspeak-lolaspeak-modules-practice-services-AudioService, reason: not valid java name */
    /* synthetic */ void m1160xa96b67de(MediaPlayer mediaPlayer) {
        mediaPlayer.seekTo(0);
        this.callback.onCompleted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput
    public void play(int i) {
        byte[] bArr = this.tracks.get(Integer.valueOf(i));
        if (bArr == null) {
            return;
        }
        if (this.mediaPlayer == null) {
            prepareAudio(bArr);
        }
        this.mediaPlayer.start();
        this.playInTitle.setAnimation("playback_dynamic.json");
        this.playInTitle.playAnimation();
        this.audioProgressUpdateHandler.post(this.audioProgressUpdateRunnable);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput
    public void pause() {
        this.audioProgressUpdateHandler.removeCallbacks(this.audioProgressUpdateRunnable);
        if (this.mediaPlayer == null) {
            return;
        }
        this.playInTitle.pauseAnimation();
        this.mediaPlayer.pause();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput
    public void stop() {
        this.audioProgressUpdateHandler.removeCallbacks(this.audioProgressUpdateRunnable);
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.stop();
        this.mediaPlayer.reset();
        this.mediaPlayer.release();
        this.mediaPlayer = null;
        this.playInTitle.pauseAnimation();
        this.playInTitle.setAnimation("playback_static.json");
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput
    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput
    public void drawWave(AudioWaveView audioWaveView, int i) {
        byte[] bArr = this.tracks.get(Integer.valueOf(i));
        if (bArr == null) {
            return;
        }
        audioWaveView.setRawData(bArr);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput
    public void seekToPercent(float f) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.seekTo(((int) (mediaPlayer.getDuration() * f)) / 100);
    }
}
