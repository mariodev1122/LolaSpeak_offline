package com.lolaspeak.lolaspeak.modules.leaderboard.networking;

import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LeaderboardNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking", f = "LeaderboardNetworking.kt", i = {0}, l = {48}, m = "saveLeaderboardUsername", n = {"username"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class LeaderboardNetworking$saveLeaderboardUsername$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LeaderboardNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LeaderboardNetworking$saveLeaderboardUsername$1(LeaderboardNetworking leaderboardNetworking, Continuation<? super LeaderboardNetworking$saveLeaderboardUsername$1> continuation) {
        super(continuation);
        this.this$0 = leaderboardNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveLeaderboardUsername(null, this);
    }
}
