package com.lolaspeak.lolaspeak.modules.readingchatreward.activity;

import android.widget.LinearLayout;
import com.lolaspeak.lolaspeak.databinding.ActivityChatRewardBinding;
import com.skydoves.balloon.Balloon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatRewardActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
final class ReadingChatRewardActivity$displayGuidedSpeakingButtons$1$1$1 implements Runnable {
    final /* synthetic */ ActivityChatRewardBinding $this_with;
    final /* synthetic */ ReadingChatRewardActivity this$0;

    ReadingChatRewardActivity$displayGuidedSpeakingButtons$1$1$1(ReadingChatRewardActivity readingChatRewardActivity, ActivityChatRewardBinding activityChatRewardBinding) {
        this.this$0 = readingChatRewardActivity;
        this.$this_with = activityChatRewardBinding;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Balloon guidedSpeakingBalloon;
        guidedSpeakingBalloon = this.this$0.getGuidedSpeakingBalloon();
        LinearLayout guidedChatButton = this.$this_with.guidedChatButton;
        Intrinsics.checkNotNullExpressionValue(guidedChatButton, "guidedChatButton");
        Balloon.showAlignTop$default(guidedSpeakingBalloon, guidedChatButton, 0, 0, 6, null);
    }
}
