package com.lolaspeak.lolaspeak.modules.watchlist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WatchListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.watchlist.networking.WatchListNetworking", f = "WatchListNetworking.kt", i = {0}, l = {9}, m = "getWatchPack", n = {"packId"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class WatchListNetworking$getWatchPack$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WatchListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WatchListNetworking$getWatchPack$1(WatchListNetworking watchListNetworking, Continuation<? super WatchListNetworking$getWatchPack$1> continuation) {
        super(continuation);
        this.this$0 = watchListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getWatchPack(0, this);
    }
}
