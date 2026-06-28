package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.media3.common.Player;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchPersonalizationViewHolder.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0017¨\u0006\t"}, d2 = {"com/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchPersonalizationViewHolder$1$1", "Landroidx/media3/common/Player$Listener;", "onIsPlayingChanged", "", "isPlaying", "", "onPlaybackStateChanged", "playbackState", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchPersonalizationViewHolder$1$1 implements Player.Listener {
    final /* synthetic */ FirstLaunchPersonalizationViewBinding $this_with;
    final /* synthetic */ FirstLaunchPersonalizationViewHolder this$0;

    FirstLaunchPersonalizationViewHolder$1$1(FirstLaunchPersonalizationViewBinding firstLaunchPersonalizationViewBinding, FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder) {
        this.$this_with = firstLaunchPersonalizationViewBinding;
        this.this$0 = firstLaunchPersonalizationViewHolder;
    }

    @Override // androidx.media3.common.Player.Listener
    public void onIsPlayingChanged(boolean isPlaying) {
        if (isPlaying) {
            this.$this_with.progressAnimation.playAnimation();
            View view = this.this$0.itemView;
            final FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder = this.this$0;
            view.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$1$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FirstLaunchPersonalizationViewHolder.this.updateCurrentPlayerProgress();
                }
            }, 40L);
            return;
        }
        this.$this_with.progressAnimation.pauseAnimation();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackStateChanged(int playbackState) {
        int i;
        FirstLaunchPageAdapter firstLaunchPageAdapter;
        if (playbackState == 4) {
            this.$this_with.progressTextView.setText("100");
            TextView creatingProgramTextView = this.$this_with.creatingProgramTextView;
            Intrinsics.checkNotNullExpressionValue(creatingProgramTextView, "creatingProgramTextView");
            ViewExtKt.invisible$default(creatingProgramTextView, false, 0L, 3, null);
            FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder = this.this$0;
            int i2 = R.string.personalizing_program_created;
            i = this.this$0.textColorWhite;
            firstLaunchPersonalizationViewHolder.animatePhaseText(i2, i);
            ViewPropertyAnimator withLayer = this.$this_with.topicContainer.animate().alpha(0.0f).setDuration(200L).withLayer();
            final FirstLaunchPersonalizationViewBinding firstLaunchPersonalizationViewBinding = this.$this_with;
            withLayer.withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$1$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    FirstLaunchPersonalizationViewHolder$1$1.onPlaybackStateChanged$lambda$0(FirstLaunchPersonalizationViewBinding.this);
                }
            }).start();
            firstLaunchPageAdapter = this.this$0.parentAdapter;
            firstLaunchPageAdapter.getOnPersonalizationComplete().invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlaybackStateChanged$lambda$0(final FirstLaunchPersonalizationViewBinding firstLaunchPersonalizationViewBinding) {
        firstLaunchPersonalizationViewBinding.topicContainer.setVisibility(8);
        firstLaunchPersonalizationViewBinding.reviewsContainer.setVisibility(0);
        firstLaunchPersonalizationViewBinding.reviewsPager.setTranslationX(firstLaunchPersonalizationViewBinding.reviewsPager.getWidth());
        firstLaunchPersonalizationViewBinding.reviewsPager.animate().translationX(0.0f).setStartDelay(100L).setDuration(300L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$1$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchPersonalizationViewHolder$1$1.onPlaybackStateChanged$lambda$0$0(FirstLaunchPersonalizationViewBinding.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlaybackStateChanged$lambda$0$0(FirstLaunchPersonalizationViewBinding firstLaunchPersonalizationViewBinding) {
        firstLaunchPersonalizationViewBinding.reviewsPager.resumeAutoScroll();
    }
}
