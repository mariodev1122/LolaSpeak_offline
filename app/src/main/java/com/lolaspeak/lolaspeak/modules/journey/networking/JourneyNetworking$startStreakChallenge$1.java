package com.lolaspeak.lolaspeak.modules.journey.networking;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: JourneyNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking", f = "JourneyNetworking.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "startStreakChallenge", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class JourneyNetworking$startStreakChallenge$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JourneyNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyNetworking$startStreakChallenge$1(JourneyNetworking journeyNetworking, Continuation<? super JourneyNetworking$startStreakChallenge$1> continuation) {
        super(continuation);
        this.this$0 = journeyNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.startStreakChallenge(this);
    }
}
