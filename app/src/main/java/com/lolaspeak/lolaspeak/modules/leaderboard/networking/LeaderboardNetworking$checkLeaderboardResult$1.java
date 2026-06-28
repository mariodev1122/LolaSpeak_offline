package com.lolaspeak.lolaspeak.modules.leaderboard.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: LeaderboardNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking", f = "LeaderboardNetworking.kt", i = {}, l = {LockFreeTaskQueueCore.FROZEN_SHIFT}, m = "checkLeaderboardResult", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class LeaderboardNetworking$checkLeaderboardResult$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LeaderboardNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LeaderboardNetworking$checkLeaderboardResult$1(LeaderboardNetworking leaderboardNetworking, Continuation<? super LeaderboardNetworking$checkLeaderboardResult$1> continuation) {
        super(continuation);
        this.this$0 = leaderboardNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.checkLeaderboardResult(this);
    }
}
