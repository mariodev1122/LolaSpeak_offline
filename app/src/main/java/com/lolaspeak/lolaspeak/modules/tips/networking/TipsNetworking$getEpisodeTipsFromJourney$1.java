package com.lolaspeak.lolaspeak.modules.tips.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: TipsNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking", f = "TipsNetworking.kt", i = {0, 0}, l = {20}, m = "getEpisodeTipsFromJourney", n = {"episodeId", "unitId"}, s = {"I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class TipsNetworking$getEpisodeTipsFromJourney$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TipsNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TipsNetworking$getEpisodeTipsFromJourney$1(TipsNetworking tipsNetworking, Continuation<? super TipsNetworking$getEpisodeTipsFromJourney$1> continuation) {
        super(continuation);
        this.this$0 = tipsNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getEpisodeTipsFromJourney(0, 0, this);
    }
}
