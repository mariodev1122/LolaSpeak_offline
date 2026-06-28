package com.lolaspeak.lolaspeak.modules.practice.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PracticeNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking", f = "PracticeNetworking.kt", i = {0, 0}, l = {20}, m = "getData", n = {"episodeId", "unitId"}, s = {"I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class PracticeNetworking$getData$3 extends ContinuationImpl {
    int I$0;
    int I$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PracticeNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PracticeNetworking$getData$3(PracticeNetworking practiceNetworking, Continuation<? super PracticeNetworking$getData$3> continuation) {
        super(continuation);
        this.this$0 = practiceNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getData(0, 0, this);
    }
}
