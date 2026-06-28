package com.lolaspeak.lolaspeak.modules.main.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MainNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking", f = "MainNetworking.kt", i = {0}, l = {11}, m = "healthCheck", n = {"secsFromGmt"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class MainNetworking$healthCheck$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MainNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainNetworking$healthCheck$1(MainNetworking mainNetworking, Continuation<? super MainNetworking$healthCheck$1> continuation) {
        super(continuation);
        this.this$0 = mainNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.healthCheck(this);
    }
}
