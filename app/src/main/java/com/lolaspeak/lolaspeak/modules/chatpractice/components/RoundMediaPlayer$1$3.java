package com.lolaspeak.lolaspeak.modules.chatpractice.components;

import androidx.media3.common.Player;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.databinding.RoundMediaPlayerBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RoundMediaPlayer.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/lolaspeak/lolaspeak/modules/chatpractice/components/RoundMediaPlayer$1$3", "Landroidx/media3/common/Player$Listener;", "onIsPlayingChanged", "", "isPlaying", "", "onPlaybackStateChanged", "playbackState", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RoundMediaPlayer$1$3 implements Player.Listener {
    final /* synthetic */ RoundMediaPlayerBinding $this_with;
    final /* synthetic */ RoundMediaPlayer this$0;

    RoundMediaPlayer$1$3(RoundMediaPlayer roundMediaPlayer, RoundMediaPlayerBinding roundMediaPlayerBinding) {
        this.this$0 = roundMediaPlayer;
        this.$this_with = roundMediaPlayerBinding;
    }

    @Override // androidx.media3.common.Player.Listener
    public void onIsPlayingChanged(boolean isPlaying) {
        Function0 function0;
        RoundMediaPlayer.MediaType mediaType;
        Function0 function02;
        if (isPlaying) {
            mediaType = this.this$0.currentMediaType;
            if (mediaType == RoundMediaPlayer.MediaType.VIDEO) {
                this.$this_with.coverImage.setVisibility(8);
            }
            function02 = this.this$0.onPlayListener;
            if (function02 != null) {
                function02.invoke();
            }
            final RoundMediaPlayer roundMediaPlayer = this.this$0;
            roundMediaPlayer.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer$1$3$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    RoundMediaPlayer.this.getCurrentPlayerPosition();
                }
            }, 40L);
            return;
        }
        function0 = this.this$0.onPauseListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackStateChanged(int playbackState) {
        if (playbackState == 4) {
            this.$this_with.playerProgress.setProgress(10000, true);
            final RoundMediaPlayer roundMediaPlayer = this.this$0;
            final RoundMediaPlayerBinding roundMediaPlayerBinding = this.$this_with;
            roundMediaPlayer.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer$1$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    RoundMediaPlayer$1$3.onPlaybackStateChanged$lambda$0(RoundMediaPlayerBinding.this, roundMediaPlayer);
                }
            }, 400L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlaybackStateChanged$lambda$0(RoundMediaPlayerBinding roundMediaPlayerBinding, final RoundMediaPlayer roundMediaPlayer) {
        roundMediaPlayerBinding.audioAnimation.pauseAnimation();
        roundMediaPlayerBinding.audioAnimation.setVisibility(4);
        CircularProgressIndicator playerProgress = roundMediaPlayerBinding.playerProgress;
        Intrinsics.checkNotNullExpressionValue(playerProgress, "playerProgress");
        ViewExtKt.gone$default(playerProgress, false, 0L, 2, null);
        roundMediaPlayerBinding.playerProgress.setProgress(0);
        roundMediaPlayer.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer$1$3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RoundMediaPlayer$1$3.onPlaybackStateChanged$lambda$0$0(RoundMediaPlayer.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlaybackStateChanged$lambda$0$0(RoundMediaPlayer roundMediaPlayer) {
        Function0 function0;
        function0 = roundMediaPlayer.onCompleteListener;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
