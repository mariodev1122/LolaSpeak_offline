package com.lolaspeak.lolaspeak.modules.studybuddy.activity;

import android.os.Handler;
import androidx.media3.exoplayer.ExoPlayer;
import com.lolaspeak.lolaspeak.components.AmplitudeAudioProcessor;
import com.lolaspeak.lolaspeak.databinding.ActivityStudyBuddyBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyActivity.kt */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivity$updateAmplitudeRunnable$1", "Ljava/lang/Runnable;", "run", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyActivity$updateAmplitudeRunnable$1 implements Runnable {
    final /* synthetic */ StudyBuddyActivity this$0;

    StudyBuddyActivity$updateAmplitudeRunnable$1(StudyBuddyActivity studyBuddyActivity) {
        this.this$0 = studyBuddyActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2;
        Handler handler;
        ExoPlayer exoPlayer3;
        AmplitudeAudioProcessor amplitudeAudioProcessor;
        ActivityStudyBuddyBinding activityStudyBuddyBinding;
        exoPlayer = this.this$0.tasksPlayer;
        if (exoPlayer != null) {
            exoPlayer3 = this.this$0.tasksPlayer;
            ActivityStudyBuddyBinding activityStudyBuddyBinding2 = null;
            if (exoPlayer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
                exoPlayer3 = null;
            }
            if (exoPlayer3.isPlaying()) {
                amplitudeAudioProcessor = this.this$0.amplitudeProcessor;
                int currentAmplitude = amplitudeAudioProcessor.getCurrentAmplitude();
                activityStudyBuddyBinding = this.this$0.binding;
                if (activityStudyBuddyBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityStudyBuddyBinding2 = activityStudyBuddyBinding;
                }
                activityStudyBuddyBinding2.taskAmplitudeView.setAmplitude(currentAmplitude);
            }
        }
        exoPlayer2 = this.this$0.tasksPlayer;
        if (exoPlayer2 == null || this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return;
        }
        handler = this.this$0.uiHandler;
        handler.postDelayed(this, 100L);
    }
}
