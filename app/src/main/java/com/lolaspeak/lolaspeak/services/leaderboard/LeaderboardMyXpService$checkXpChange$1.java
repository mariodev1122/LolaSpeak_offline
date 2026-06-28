package com.lolaspeak.lolaspeak.services.leaderboard;

import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LeaderboardMyXpService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService", f = "LeaderboardMyXpService.kt", i = {1, 1, 1, 1, 1}, l = {22, 34}, m = "checkXpChange", n = {"type", "activity", "notificationResult", "xpDelta", "newPosition"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class LeaderboardMyXpService$checkXpChange$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LeaderboardMyXpService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LeaderboardMyXpService$checkXpChange$1(LeaderboardMyXpService leaderboardMyXpService, Continuation<? super LeaderboardMyXpService$checkXpChange$1> continuation) {
        super(continuation);
        this.this$0 = leaderboardMyXpService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.checkXpChange(this);
    }
}
